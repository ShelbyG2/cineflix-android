package com.shelbyg2.cineflix.data.models

import com.squareup.moshi.Json

data class SearchResult(
    val results: List<Movie> = emptyList(),
    val page: Int = 0,
    @Json(name = "total_pages")
    val totalPages: Int = 0,
    @Json(name = "total_results")
    val totalResults: Int = 0
)
