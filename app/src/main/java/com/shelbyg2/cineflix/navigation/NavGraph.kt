package com.shelbyg2.cineflix.navigation

import android.content.Context
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.shelbyg2.cineflix.ui.screens.FavoritesScreen
import com.shelbyg2.cineflix.ui.screens.HomeScreen
import com.shelbyg2.cineflix.ui.screens.MovieDetailsScreen
import com.shelbyg2.cineflix.ui.screens.SearchScreen
import com.shelbyg2.cineflix.ui.screens.VideoPlayerScreen
import com.shelbyg2.cineflix.ui.viewmodel.HomeViewModel
import com.shelbyg2.cineflix.ui.viewmodel.MovieDetailsViewModel
import com.shelbyg2.cineflix.ui.viewmodel.SearchViewModel
import com.shelbyg2.cineflix.ui.viewmodel.WatchHistoryViewModel
import com.shelbyg2.cineflix.ui.viewmodel.ViewModelFactory

@Composable
fun CineflixNavigation(
    navController: NavHostController,
    context: Context
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Check if current route is a detail/nested screen
    val showBottomBar = currentRoute in listOf(
        NavRoute.Home.route,
        NavRoute.Search.route,
        NavRoute.Favorites.route
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                BottomNavigationBar(
                    currentRoute = currentRoute,
                    onHomeClick = {
                        navController.navigate(NavRoute.Home.route) {
                            popUpTo(NavRoute.Home.route) { inclusive = true }
                        }
                    },
                    onSearchClick = {
                        navController.navigate(NavRoute.Search.route) {
                            popUpTo(NavRoute.Home.route)
                        }
                    },
                    onFavoritesClick = {
                        navController.navigate(NavRoute.Favorites.route) {
                            popUpTo(NavRoute.Home.route)
                        }
                    }
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = NavRoute.Home.route,
            modifier = Modifier.padding(
                top = paddingValues.calculateTopPadding(),
                bottom = paddingValues.calculateBottomPadding()
            )
        ) {
            composable(NavRoute.Home.route) {
                HomeScreen(
                    viewModel = viewModel(factory = ViewModelFactory(context)),
                    onMovieClick = { movieId ->
                        navController.navigate(NavRoute.MovieDetails.createRoute(movieId))
                    }
                )
            }

            composable(NavRoute.Search.route) {
                SearchScreen(
                    viewModel = viewModel(factory = ViewModelFactory(context)),
                    onMovieClick = { movieId ->
                        navController.navigate(NavRoute.MovieDetails.createRoute(movieId))
                    }
                )
            }

            composable(NavRoute.Favorites.route) {
                FavoritesScreen(
                    viewModel = viewModel(factory = ViewModelFactory(context)),
                    onMovieClick = { movieId ->
                        navController.navigate(NavRoute.MovieDetails.createRoute(movieId))
                    }
                )
            }

            composable(NavRoute.MovieDetails.route) { backStackEntry ->
                val movieId = backStackEntry.arguments?.getString("movieId")?.toIntOrNull() ?: 0
                MovieDetailsScreen(
                    movieId = movieId,
                    viewModel = viewModel(factory = ViewModelFactory(context)),
                    watchHistoryViewModel = viewModel(factory = ViewModelFactory(context)),
                    onBackClick = { navController.popBackStack() },
                    onWatchClick = {
                        navController.navigate(NavRoute.VideoPlayer.createRoute(movieId))
                    }
                )
            }

            composable(NavRoute.VideoPlayer.route) { backStackEntry ->
                val movieId = backStackEntry.arguments?.getString("movieId")?.toIntOrNull() ?: 0
                VideoPlayerScreen(
                    movieId = movieId,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}

@Composable
fun BottomNavigationBar(
    currentRoute: String?,
    onHomeClick: () -> Unit,
    onSearchClick: () -> Unit,
    onFavoritesClick: () -> Unit
) {
    NavigationBar {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") },
            selected = currentRoute == NavRoute.Home.route,
            onClick = onHomeClick
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Search, contentDescription = "Search") },
            label = { Text("Search") },
            selected = currentRoute == NavRoute.Search.route,
            onClick = onSearchClick
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Favorite, contentDescription = "Favorites") },
            label = { Text("Favorites") },
            selected = currentRoute == NavRoute.Favorites.route,
            onClick = onFavoritesClick
        )
    }
}
