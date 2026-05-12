package com.shelbyg2.cineflix.data.repository

import com.shelbyg2.cineflix.data.models.Movie
import com.shelbyg2.cineflix.data.models.SearchResult
import com.shelbyg2.cineflix.data.models.VideoResponse
import com.shelbyg2.cineflix.network.CustomStreamingApiService
import com.shelbyg2.cineflix.network.RetrofitClient
import com.shelbyg2.cineflix.network.StreamingContent
import com.shelbyg2.cineflix.network.StreamingSearchResponse
import com.shelbyg2.cineflix.network.StreamingUrlResponse

class MovieRepository {
    private val apiService = RetrofitClient.getTmdbApiService()

    /**
     * TODO: Uncomment this line to enable custom streaming API
     * private val streamingService = RetrofitClient.getCustomStreamingService()
     */

    suspend fun getTrendingMovies(): Result<SearchResult> = try {
        Result.success(apiService.getTrendingMovies())
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getPopularMovies(page: Int = 1): Result<SearchResult> = try {
        Result.success(apiService.getPopularMovies(page = page))
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getTopRatedMovies(page: Int = 1): Result<SearchResult> = try {
        Result.success(apiService.getTopRatedMovies(page = page))
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun searchMovies(query: String, page: Int = 1): Result<SearchResult> = try {
        if (query.isBlank()) {
            Result.success(SearchResult())
        } else {
            Result.success(apiService.searchMovies(query, page = page))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getMovieDetails(movieId: Int): Result<Movie> = try {
        Result.success(apiService.getMovieDetails(movieId))
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getMovieVideos(movieId: Int): Result<VideoResponse> = try {
        Result.success(apiService.getMovieVideos(movieId))
    } catch (e: Exception) {
        Result.failure(e)
    }

    // ============================================================
    // CUSTOM STREAMING API METHODS
    // ============================================================
    // Uncomment the streamingService line above to enable these

    /**
     * Search custom streaming API
     * TODO: Uncomment once you add your API base URL to ApiConstants
     */
    suspend fun searchCustomStreamingApi(
        query: String,
        page: Int = 1
    ): Result<List<StreamingContent>> = try {
        val streamingService = RetrofitClient.getCustomStreamingService()
        val response = streamingService.searchContent(query, page)
        Result.success(response.results)
    } catch (e: Exception) {
        Result.failure(e)
    }

    /**
     * Get trending from custom streaming API
     * TODO: Uncomment once you add your API base URL to ApiConstants
     */
    suspend fun getTrendingFromCustomApi(
        page: Int = 1
    ): Result<List<StreamingContent>> = try {
        val streamingService = RetrofitClient.getCustomStreamingService()
        val response = streamingService.getTrending(page)
        Result.success(response.results)
    } catch (e: Exception) {
        Result.failure(e)
    }

    /**
     * Get streaming URL from custom API
     * TODO: Uncomment once you add your API base URL to ApiConstants
     *
     * This method fetches the direct playable video URL
     * Your API must return a valid HTTP URL (MP4, M3U8, WebM, etc.)
     */
    suspend fun getStreamingUrl(
        contentId: String
    ): Result<String> = try {
        val streamingService = RetrofitClient.getCustomStreamingService()
        val response = streamingService.getStreamUrl(contentId)
        Result.success(response.url)  // Return the direct video URL
    } catch (e: Exception) {
        Result.failure(e)
    }

    /**
     * Get content details from custom API
     * TODO: Uncomment once you add your API base URL to ApiConstants
     */
    suspend fun getCustomStreamingDetails(
        contentId: String
    ): Result<StreamingContent> = try {
        val streamingService = RetrofitClient.getCustomStreamingService()
        Result.success(streamingService.getContentDetails(contentId))
    } catch (e: Exception) {
        Result.failure(e)
    }
}
