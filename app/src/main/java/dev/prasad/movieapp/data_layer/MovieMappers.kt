package dev.prasad.movieapp.data_layer



import dev.prasad.movieapp.domain_layer.Movie
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Long.toDateString(): String {
    val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    return sdf.format(Date(this * 1000))
}

// API DTO → Domain
fun MovieDto.toDomain(): Movie {
    return Movie(
        id = id,
        title = title,
        releaseDate = releaseDate.toString(),
        rating = rating.imdb,
        posterUrl = posterUrl,
        description = description
    )
}

fun MovieEntity.toDomain(): Movie {
    return Movie(
        id = id,
        title = title,
        releaseDate = releaseDate,
        rating = rating,
        posterUrl = posterUrl,
        description = null
    )
}

fun Movie.toEntity(): MovieEntity {
    return MovieEntity(
        id = id,
        title = title,
        releaseDate = releaseDate,
        rating = rating,
        posterUrl = posterUrl
    )
}
