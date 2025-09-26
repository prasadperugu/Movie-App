package dev.prasad.movieapp.presentation_layer

import dev.prasad.movieapp.domain_layer.Movie

sealed class MovieUiState {
    object Loading : MovieUiState()
    data class Success(val movies: List<Movie>) : MovieUiState()
    data class Error(val message: String) : MovieUiState()
}
