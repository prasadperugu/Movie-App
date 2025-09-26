package dev.prasad.movieapp.presentation_layer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.prasad.movieapp.domain_layer.MovieRepository
import dev.prasad.movieapp.domain_layer.Movie
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookmarksViewModel @Inject constructor(
    private val repo: MovieRepository
) : ViewModel() {

    private val _bookmarks = MutableStateFlow<List<Movie>>(emptyList())
    val bookmarks = _bookmarks.asStateFlow()

    fun loadBookmarks() {
        viewModelScope.launch {
            try {
                _bookmarks.value = repo.getBookmarks()
            } catch (_: Exception) {
                _bookmarks.value = emptyList()
            }
        }
    }
}

