package com.shelbyg2.cineflix.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shelbyg2.cineflix.ui.components.MovieCard
import com.shelbyg2.cineflix.ui.viewmodel.WatchHistoryViewModel

@Composable
fun FavoritesScreen(
    viewModel: WatchHistoryViewModel,
    onMovieClick: (Int) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val favorites by viewModel.favorites.collectAsState(initial = emptyList())
    val error by viewModel.error.collectAsState()

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        if (error != null) {
            Text(
                text = "Error: ${error}",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(16.dp)
            )
        }

        if (favorites.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("No favorites yet")
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(favorites) { watchItem ->
                    MovieCard(
                        movie = com.shelbyg2.cineflix.data.models.Movie(
                            id = watchItem.movieId,
                            title = watchItem.title,
                            overview = "",
                            posterPath = watchItem.posterPath,
                            backdropPath = null,
                            releaseDate = null,
                            voteAverage = 0.0,
                            voteCount = 0,
                            popularity = 0.0
                        ),
                        onClick = { onMovieClick(watchItem.movieId) }
                    )
                }
            }
        }
    }
}
