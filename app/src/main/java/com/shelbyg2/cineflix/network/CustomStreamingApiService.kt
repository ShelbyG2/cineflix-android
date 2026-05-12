package com.shelbyg2.cineflix.network

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * ============================================================
 * CUSTOM STREAMING API SERVICE
 * ============================================================
 *
 * STEP 1: Modify the endpoints below to match your API
 * STEP 2: Update response models (StreamingContent, etc.)
 * STEP 3: Add your API base URL to ApiConstants.kt
 *
 * Example endpoints your API might have:
 * - GET /api/search?query=movie
 * - GET /api/trending
 * - GET /api/movie/{id}
 * - GET /api/stream/{id}
 */
interface CustomStreamingApiService {

    // =====================================================
    // TODO: Modify these endpoints to match your API
    // =====================================================

    @GET("search")  // TODO: Change "search" to your API endpoint
    suspend fun searchContent(
        @Query("q") query: String,
        @Query("page") page: Int = 1
    ): StreamingSearchResponse

    @GET("trending")  // TODO: Change "trending" to your API endpoint
    suspend fun getTrending(
        @Query("page") page: Int = 1
    ): StreamingSearchResponse

    @GET("content/{id}")  // TODO: Change "content/{id}" to your API endpoint
    suspend fun getContentDetails(
        @Path("id") contentId: String
    ): StreamingContent

    @GET("stream/{id}")  // TODO: Change "stream/{id}" to your API endpoint
    suspend fun getStreamUrl(
        @Path("id") contentId: String
    ): StreamingUrlResponse
}

// ============================================================
// DATA MODELS - MODIFY THESE TO MATCH YOUR API RESPONSE
// ============================================================

/**
 * TODO: Update fields to match your API response
 * Example your API might return:
 * {
 *   "results": [...],
 *   "page": 1,
 *   "totalPages": 50,
 *   "totalResults": 1000
 * }
 */
data class StreamingSearchResponse(
    val results: List<StreamingContent> = emptyList(),
    val page: Int = 0,
    val totalPages: Int = 0,
    val totalResults: Int = 0
)

/**
 * TODO: Update fields to match your API response structure
 * Your API JSON might look like:
 * {
 *   "id": "123",
 *   "title": "Movie Name",
 *   "poster": "https://...",
 *   "streamUrl": "https://..."
 * }
 *
 * If your API uses different field names, adjust the @SerializedName annotations
 * Example: @SerializedName("poster_url") val posterUrl: String?
 */
data class StreamingContent(
    val id: String,                          // TODO: Match your API field name
    val title: String,                       // TODO: Match your API field name
    val description: String? = null,         // TODO: Match your API field name
    val posterUrl: String? = null,           // TODO: Match your API field name
    val backdropUrl: String? = null,         // TODO: Match your API field name
    val releaseDate: String? = null,         // TODO: Match your API field name
    val rating: Double = 0.0,                // TODO: Match your API field name
    val duration: Int? = null,               // TODO: Match your API field name
    val genres: List<String> = emptyList(),  // TODO: Match your API field name
    val streamUrl: String? = null,           // TODO: Match your API field name (must be direct video URL)
    val quality: String? = null              // TODO: Match your API field name
)

/**
 * TODO: Update to match your streaming URL response
 * Your API might return:
 * {
 *   "id": "123",
 *   "url": "https://stream.example.com/video.mp4",
 *   "quality": "720p"
 * }
 */
data class StreamingUrlResponse(
    val id: String,                          // TODO: Match your API field name
    val url: String,                         // TODO: Match your API field name (MUST be playable video URL)
    val quality: String? = null,
    val format: String? = null
)
