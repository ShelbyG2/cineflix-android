package com.shelbyg2.cineflix.network

object ApiConstants {
    const val BASE_URL = "https://api.themoviedb.org/3/"
    const val TMDB_API_KEY = "1b64d459765e0efcc9b49d810bd3602d"  // Replace with your API key from https://www.themoviedb.org/settings/api

    // =====================================================
    // TODO: Add your custom streaming API base URL here
    // Example: "https://your-api-server.com/api/"
    // =====================================================
    const val CUSTOM_API_BASE_URL = "https://your-api-endpoint.com/api/"

    // Endpoints
    const val TRENDING_MOVIES = "trending/movie/week"
    const val POPULAR_MOVIES = "movie/popular"
    const val TOP_RATED_MOVIES = "movie/top_rated"
    const val SEARCH_MOVIES = "search/movie"
    const val MOVIE_DETAILS = "movie/{movie_id}"
    const val MOVIE_VIDEOS = "movie/{movie_id}/videos"

    // Poster & Backdrop image base URL
    const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500"
}
