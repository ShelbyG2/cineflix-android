package com.shelbyg2.cineflix.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.shelbyg2.cineflix.data.models.Movie
import com.shelbyg2.cineflix.network.ApiConstants
import com.shelbyg2.cineflix.ui.theme.NetflixRed

@Composable
fun MovieCard(
    movie: Movie,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .width(150.dp)
            .clickable { onClick() }
    ) {
        // Movie Image with Overlay
        Box(
            modifier = Modifier
                .width(150.dp)
                .height(225.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
        ) {
            // Poster Image
            if (movie.posterPath != null) {
                AsyncImage(
                    model = ApiConstants.IMAGE_BASE_URL + movie.posterPath,
                    contentDescription = movie.title,
                    modifier = Modifier
                        .width(150.dp)
                        .height(225.dp),
                    contentScale = ContentScale.Crop
                )
            }

            // Gradient Overlay (bottom to top)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(225.dp)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.15f),
                                Color.Black.copy(alpha = 0.4f)
                            ),
                            startY = 50f,
                            endY = 225f
                        )
                    )
            )

            // Rating Badge - Netflix Red Style
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .background(
                        NetflixRed,
                        RoundedCornerShape(4.dp)
                    )
                    .padding(horizontal = 6.dp, vertical = 3.dp)
            ) {
                Text(
                    text = "⭐ %.1f".format(movie.voteAverage),
                    color = Color.White,
                    style = MaterialTheme.typography.labelSmall
                )
            }

            // Title at Bottom (on gradient)
            Text(
                text = movie.title,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(8.dp)
                    .fillMaxWidth(0.9f),
                style = MaterialTheme.typography.labelLarge,
                color = Color.White
            )
        }
    }
}
