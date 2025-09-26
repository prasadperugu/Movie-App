package dev.prasad.movieapp.presentation_layer

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController

@Composable
fun MovieDetailScreen(
    movieId: String,
    navController: NavHostController?,
    viewModel: MovieDetailViewModel = hiltViewModel()
) {
    val movie by viewModel.movie.collectAsState()
    val context = LocalContext.current

    // collect toast events
    LaunchedEffect(Unit) {
        viewModel.events.collect { message ->
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }

    LaunchedEffect(movieId) { viewModel.load(movieId) }

    movie?.let { m ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            AsyncImage(
                model = m.posterUrl,
                contentDescription = m.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = m.title,
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(Modifier.height(6.dp))
            Text(text = "Release: ${m.releaseDate}")
            Text(text = "Rating: ${m.rating}")
            Spacer(Modifier.height(12.dp))
            Text(text = m.description ?: "No description available")
            Spacer(Modifier.height(20.dp))
            Button(
                onClick = { viewModel.toggleBookmark() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (m.isBookmarked) "Remove Bookmark" else "Bookmark")
            }
        }
    } ?: run {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    }
}

