package com.shelbyg2.cineflix.network

import com.shelbyg2.cineflix.data.models.Movie
import com.shelbyg2.cineflix.data.models.SearchResult
import com.shelbyg2.cineflix.data.models.VideoResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TmdbApiService {
    @GET(ApiConstants.TRENDING_MOVIES)
    suspend fun getTrendingMovies(
        @Query("api_key") apiKey: String = ApiConstants.TMDB_API_KEY
    ): SearchResult

    @GET(ApiConstants.POPULAR_MOVIES)
    suspend fun getPopularMovies(
        @Query("api_key") apiKey: String = ApiConstants.TMDB_API_KEY,
        @Query("page") page: Int = 1
    ): SearchResult

    @GET(ApiConstants.TOP_RATED_MOVIES)
    suspend fun getTopRatedMovies(
        @Query("api_key") apiKey: String = ApiConstants.TMDB_API_KEY,
        @Query("page") page: Int = 1
    ): SearchResult

    @GET(ApiConstants.SEARCH_MOVIES)
    suspend fun searchMovies(
        @Query("query") query: String,
        @Query("api_key") apiKey: String = ApiConstants.TMDB_API_KEY,
        @Query("page") page: Int = 1
    ): SearchResult

    @GET(ApiConstants.MOVIE_DETAILS)
    suspend fun getMovieDetails(
        @Path("movie_id") movieId: Int,
        @Query("api_key") apiKey: String = ApiConstants.TMDB_API_KEY
    ): Movie

    @GET(ApiConstants.MOVIE_VIDEOS)
    suspend fun getMovieVideos(
        @Path("movie_id") movieId: Int,
        @Query("api_key") apiKey: String = ApiConstants.TMDB_API_KEY
    ): VideoResponse
}
