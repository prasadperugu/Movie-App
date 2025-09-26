    package dev.prasad.movieapp.domain_layer

    import kotlinx.coroutines.flow.Flow

    interface MovieRepository {
        fun getMovies(): Flow<List<Movie>>
        fun getMovieDetails(id: String): Flow<Movie>
        suspend fun bookmarkMovie(movie: Movie)
        suspend fun getBookmarks(): List<Movie>
        suspend fun removeBookmark(id: String)

    }
