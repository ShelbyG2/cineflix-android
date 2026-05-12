package com.shelbyg2.cineflix.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.shelbyg2.cineflix.data.models.Movie
import com.shelbyg2.cineflix.network.ApiConstants
import com.shelbyg2.cineflix.ui.components.MovieCard
import com.shelbyg2.cineflix.ui.theme.NetflixRed
import com.shelbyg2.cineflix.ui.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onMovieClick: (Int) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val trendingMovies by viewModel.trendingMovies.collectAsState()
    val popularMovies by viewModel.popularMovies.collectAsState()
    val topRatedMovies by viewModel.topRatedMovies.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    if (isLoading) {
        Column(
            modifier = modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CircularProgressIndicator(color = NetflixRed)
        }
        return
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
    ) {
        if (error != null) {
            Text(
                text = "Error: ${error}",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }

        // Featured Hero Section (first trending movie)
        if (trendingMovies.isNotEmpty()) {
            FeaturedMovieHero(
                movie = trendingMovies[0],
                onMovieClick = { onMovieClick(trendingMovies[0].id) }
            )
        }

        // Trending Section
        SectionHeader("Trending Now")
        MovieCategoryRow(
            movies = trendingMovies,
            onMovieClick = onMovieClick
        )

        // Popular Section
        SectionHeader("Popular")
        MovieCategoryRow(
            movies = popularMovies,
            onMovieClick = onMovieClick
        )

        // Top Rated Section
        SectionHeader("Top Rated")
        MovieCategoryRow(
            movies = topRatedMovies,
            onMovieClick = onMovieClick
        )
    }
}

@Composable
fun FeaturedMovieHero(
    movie: Movie,
    onMovieClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .clickable { onMovieClick() }
    ) {
        // Backdrop Image
        if (movie.backdropPath != null) {
            AsyncImage(
                model = ApiConstants.IMAGE_BASE_URL + movie.backdropPath,
                contentDescription = movie.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),
                contentScale = ContentScale.Crop
            )
        }

        // Gradient Overlay
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.5f),
                            Color.Black.copy(alpha = 0.9f)
                        ),
                        startY = 100f
                    )
                )
        )

        // Content at Bottom
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
                .fillMaxWidth(0.8f)
        ) {
            // Title
            Text(
                text = movie.title,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            // Rating
            Text(
                text = "⭐ ${String.format("%.1f", movie.voteAverage)} • ${movie.releaseDate?.substring(0, 4) ?: "N/A"}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.8f),
                modifier = Modifier.padding(top = 8.dp)
            )

            // Watch Button
            Button(
                onClick = onMovieClick,
                colors = ButtonDefaults.buttonColors(containerColor = NetflixRed),
                modifier = Modifier
                    .padding(top = 12.dp)
                    .fillMaxWidth(0.5f)
            ) {
                Text("Watch Now", color = Color.White)
            }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
    )
}

@Composable
fun MovieCategoryRow(
    movies: List<Movie>,
    onMovieClick: (Int) -> Unit
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(movies) { movie ->
            MovieCard(
                movie = movie,
                modifier = Modifier.padding(end = 12.dp),
                onClick = { onMovieClick(movie.id) }
            )
        }
    }
}
