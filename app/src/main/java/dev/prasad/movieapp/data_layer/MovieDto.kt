package dev.prasad.movieapp.data_layer

import com.google.gson.annotations.SerializedName

data class MovieDto(
    val id: String,
    val title: String,
    @SerializedName("release_date")
    val releaseDate: Long,
    val rating: RatingDto,
    @SerializedName("poster_url")
    val posterUrl: String,
    val description: String?
)

data class RatingDto(
    val imdb: Double
)

