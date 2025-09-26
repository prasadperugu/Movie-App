package dev.prasad.movieapp.data_layer

import retrofit2.http.GET
import retrofit2.http.Path

interface MovieApiService {
    @GET("movies")
    suspend fun getMovies(): List<MovieDto>

    @GET("movies/{id}")
    suspend fun getMovieDetails(@Path("id") id: String): MovieDto
}
