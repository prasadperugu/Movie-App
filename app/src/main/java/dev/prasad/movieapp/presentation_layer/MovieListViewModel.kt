package dev.prasad.movieapp.presentation_layer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.prasad.movieapp.domain_layer.BookmarkMovieUseCase
import dev.prasad.movieapp.domain_layer.GetMoviesUseCase
import dev.prasad.movieapp.domain_layer.Movie
import dev.prasad.movieapp.domain_layer.RemoveBookmarkUseCase
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieListViewModel @Inject constructor(
    private val getMovies: GetMoviesUseCase,
    private val bookmarkMovieUseCase: BookmarkMovieUseCase,
    private val removeBookmarkUseCase: RemoveBookmarkUseCase
) : ViewModel() {

    // UI state (filtered list)
    private val _state = MutableStateFlow<MovieUiState>(MovieUiState.Loading)
    val state: StateFlow<MovieUiState> = _state.asStateFlow()

    // search query stored in ViewModel (survives recompositions/navigation)
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // one-shot UI events (toasts)
    private val _events = Channel<String>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    init {
        // Combine the upstream movies flow with the search query; emit filtered results
        viewModelScope.launch {
            combine(
                getMovies().catch { emit(emptyList()) },
                _searchQuery
            ) { movies, query ->
                if (query.isBlank()) movies
                else movies.filter { it.title.contains(query, ignoreCase = true) }
            }.collect { filtered ->
                _state.value = MovieUiState.Success(filtered)
            }
        }
    }

    // update search text
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    // toggle bookmark, then refresh current list once (so bookmark icon updates)
    fun toggleBookmark(movie: Movie) {
        viewModelScope.launch {
            try {
                if (movie.isBookmarked) {
                    removeBookmarkUseCase(movie.id)
                    _events.send("Removed from favourites")
                } else {
                    bookmarkMovieUseCase(movie)
                    _events.send("Added to favourites")
                }

                // Refresh the current list once so UI updates immediately (respecting current search)
                val currentMovies = getMovies().first() // get single latest list
                val filtered = if (_searchQuery.value.isBlank()) {
                    currentMovies
                } else {
                    currentMovies.filter { it.title.contains(_searchQuery.value, ignoreCase = true) }
                }
                _state.value = MovieUiState.Success(filtered)
            } catch (e: Exception) {
                e.printStackTrace()
                _events.send("Something went wrong")
            }
        }
    }
}
