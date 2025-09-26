    package dev.prasad.movieapp.domain_layer

    class GetMoviesUseCase(private val repo: MovieRepository) {
        operator fun invoke() = repo.getMovies()
    }

    class GetMovieDetailsUseCase(private val repo: MovieRepository) {
        operator fun invoke(id: String) = repo.getMovieDetails(id)
    }

    class BookmarkMovieUseCase(private val repo: MovieRepository) {
        suspend operator fun invoke(movie: Movie) = repo.bookmarkMovie(movie)
    }

    class RemoveBookmarkUseCase(private val repo: MovieRepository) {
        suspend operator fun invoke(id: String) = repo.removeBookmark(id)
    }

