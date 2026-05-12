package com.shelbyg2.cineflix.navigation

sealed class NavRoute(val route: String) {
    object Home : NavRoute("home")
    object Search : NavRoute("search")
    object MovieDetails : NavRoute("movie_details/{movieId}") {
        fun createRoute(movieId: Int) = "movie_details/$movieId"
    }
    object Favorites : NavRoute("favorites")
    object VideoPlayer : NavRoute("video_player/{movieId}") {
        fun createRoute(movieId: Int) = "video_player/$movieId"
    }
}
