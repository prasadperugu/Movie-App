package dev.prasad.movieapp.data_layer

import android.util.Log
import dev.prasad.movieapp.domain_layer.Movie
import dev.prasad.movieapp.domain_layer.MovieRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class MovieRepositoryImpl(
    private val api: MovieApiService,
    private val dao: MovieDao
) : MovieRepository {

    override fun getMovies(): Flow<List<Movie>> = flow {
        val bookmarks = dao.getBookmarks().map { it.id }.toSet()
        val movies = api.getMovies().map { dto ->
            dto.toDomain().copy(isBookmarked = dto.id in bookmarks)
        }
        emit(movies)
    }

    override fun getMovieDetails(id: String): Flow<Movie> = flow {
        val dto = api.getMovieDetails(id).toDomain()
        val isBookmarked = dao.isBookmarked(id)
        emit(dto.copy(isBookmarked = isBookmarked))
    }

    override suspend fun bookmarkMovie(movie: Movie) {
        dao.insert(movie.toEntity())
    }

    override suspend fun removeBookmark(id: String) {
        dao.deleteById(id)
    }


    override suspend fun getBookmarks(): List<Movie> {
        return dao.getBookmarks().map { it.toDomain().copy(isBookmarked = true) }
    }
}

