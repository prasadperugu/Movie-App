package dev.prasad.movieapp.di

import android.app.Application
import androidx.room.Room
import dev.prasad.movieapp.data_layer.MovieApiService
import dev.prasad.movieapp.data_layer.MovieDao
import dev.prasad.movieapp.data_layer.MovieRepositoryImpl
import dev.prasad.movieapp.domain_layer.*
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.prasad.movieapp.data_layer.MovieDatabase
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideApi(): MovieApiService {
        val logger = okhttp3.logging.HttpLoggingInterceptor().apply {
            level = okhttp3.logging.HttpLoggingInterceptor.Level.BODY
        }
        val client = okhttp3.OkHttpClient.Builder()
            .addInterceptor(logger)
            .build()

        return retrofit2.Retrofit.Builder()
            .baseUrl("https://68cc08ab716562cf507620db.mockapi.io/") // ✅ must end with /
            .client(client)
            .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
            .build()
            .create(MovieApiService::class.java)
    }


    @Provides
    @Singleton
    fun provideDatabase(app: Application): MovieDatabase =
        Room.databaseBuilder(app, MovieDatabase::class.java, "movies.db").build()

    @Provides
    fun provideDao(db: MovieDatabase): MovieDao = db.movieDao()

    @Provides
    @Singleton
    fun provideRepository(api: MovieApiService, dao: MovieDao): MovieRepository =
        MovieRepositoryImpl(api, dao)

    // UseCases
    @Provides
    fun provideGetMoviesUseCase(repo: MovieRepository) = GetMoviesUseCase(repo)

    @Provides
    fun provideGetMovieDetailsUseCase(repo: MovieRepository) = GetMovieDetailsUseCase(repo)

    @Provides
    fun provideBookmarkMovieUseCase(repo: MovieRepository) = BookmarkMovieUseCase(repo)

    @Provides
    fun provideRemoveBookmarkUseCase(repo: MovieRepository) = RemoveBookmarkUseCase(repo)

}
