package dev.prasad.movieapp.domain_layer

data class Movie(
    val id: String,
    val title: String,
    val releaseDate: String,
    val rating: Double,
    val posterUrl: String,
    val description: String? = null,
    val isBookmarked: Boolean = false

)


