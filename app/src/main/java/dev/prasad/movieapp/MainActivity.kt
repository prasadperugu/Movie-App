    package dev.prasad.movieapp
    import android.os.Bundle
    import androidx.activity.ComponentActivity
    import androidx.activity.compose.setContent
    import androidx.compose.material3.MaterialTheme
    import androidx.compose.runtime.Composable
    import androidx.navigation.compose.NavHost
    import androidx.navigation.compose.composable
    import androidx.navigation.compose.rememberNavController
    import dagger.hilt.android.AndroidEntryPoint
    import dev.prasad.movieapp.presentation_layer.BookmarksScreen
    import dev.prasad.movieapp.presentation_layer.MovieDetailScreen
    import dev.prasad.movieapp.presentation_layer.MovieListScreen

    @AndroidEntryPoint
    class MainActivity : ComponentActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContent {
                MovieAppEntry()
            }
        }
    }

    @Composable
    fun MovieAppEntry() {
        MaterialTheme {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "movies") {
                composable("movies") {
                    MovieListScreen(navController = navController)
                }
                composable("details/{movieId}") { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("movieId") ?: return@composable
                    MovieDetailScreen(movieId = id, navController = navController)
                }
                composable("bookmarks") {
                    BookmarksScreen(navController = navController)
                }
            }
        }
    }
