package dev.prasad.movieapp.presentation_layer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.prasad.movieapp.domain_layer.GetMovieDetailsUseCase
import dev.prasad.movieapp.domain_layer.BookmarkMovieUseCase
import dev.prasad.movieapp.domain_layer.RemoveBookmarkUseCase
import dev.prasad.movieapp.domain_layer.Movie
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import javax.inject.Inject

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    private val getDetails: GetMovieDetailsUseCase,
    private val bookmarkUseCase: BookmarkMovieUseCase,
    private val removeBookmarkUseCase: RemoveBookmarkUseCase
) : ViewModel() {

    private val _movie = MutableStateFlow<Movie?>(null)
    val movie = _movie.asStateFlow()

    // one-shot toast messages
    private val _events = Channel<String>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun load(id: String) {
        viewModelScope.launch {
            getDetails(id).collect { _movie.value = it }
        }
    }

    fun toggleBookmark() {
        _movie.value?.let { movie ->
            viewModelScope.launch {
                try {
                    if (movie.isBookmarked) {
                        removeBookmarkUseCase(movie.id)
                        _events.send("Removed from favourites")
                        _movie.value = movie.copy(isBookmarked = false)
                    } else {
                        bookmarkUseCase(movie)
                        _events.send("Added to favourites")
                        _movie.value = movie.copy(isBookmarked = true)
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    _events.send("Something went wrong")
                }
            }
        }
    }
}
