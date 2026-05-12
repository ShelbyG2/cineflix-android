package com.shelbyg2.cineflix.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.shelbyg2.cineflix.network.ApiConstants
import com.shelbyg2.cineflix.ui.viewmodel.MovieDetailsViewModel
import com.shelbyg2.cineflix.ui.viewmodel.WatchHistoryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieDetailsScreen(
    movieId: Int,
    viewModel: MovieDetailsViewModel,
    watchHistoryViewModel: WatchHistoryViewModel,
    onBackClick: () -> Unit = {},
    onWatchClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val movieDetails by viewModel.movieDetails.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    
    // Check if movie is favorite
    val favorites by watchHistoryViewModel.favorites.collectAsState(initial = emptyList())
    val isFavorite = favorites.any { it.movieId == movieId }

    // Load movie details when screen opens
    LaunchedEffect(movieId) {
        viewModel.loadMovieDetails(movieId)
    }

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        // Top App Bar
        TopAppBar(
            title = { Text(movieDetails?.title ?: "Movie Details") },
            navigationIcon = {
                IconButton(onClick = onBackClick) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
            }
        )

        if (isLoading) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (error != null) {
            Text(
                text = "Error: ${error}",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(16.dp)
            )
        } else if (movieDetails != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                val movie = movieDetails!!

                // Backdrop Image
                if (movie.backdropPath != null) {
                    AsyncImage(
                        model = ApiConstants.IMAGE_BASE_URL + movie.backdropPath,
                        contentDescription = movie.title,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        contentScale = ContentScale.Crop
                    )
                }

                // Title & Rating
                Text(
                    text = movie.title,
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Text(
                    text = "Rating: ${String.format("%.1f", movie.voteAverage)}/10 (${movie.voteCount} votes)",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                // Release Date
                if (movie.releaseDate != null) {
                    Text(
                        text = "Release Date: ${movie.releaseDate}",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                }

                // Overview
                Text(
                    text = "Overview",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = movie.overview,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                // Action Buttons
                Button(
                    onClick = onWatchClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {
                    Text("Watch Now")
                }

                Button(
                    onClick = {
                        if (isFavorite) {
                            watchHistoryViewModel.toggleFavorite(movieId, false)
                        } else {
                            movieDetails?.let { movie ->
                                watchHistoryViewModel.addToWatchHistory(
                                    movieId = movie.id,
                                    title = movie.title,
                                    posterPath = movie.posterPath
                                )
                                watchHistoryViewModel.toggleFavorite(movieId, true)
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Add to favorites"
                    )
                    Text(if (isFavorite) " Remove from Favorites" else " Add to Favorites")
                }
            }
        }
    }
}
