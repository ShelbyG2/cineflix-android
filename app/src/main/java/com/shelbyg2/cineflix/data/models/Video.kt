package com.shelbyg2.cineflix.data.models

import com.squareup.moshi.Json

data class VideoResponse(
    @Json(name = "id")
    val id: Int,
    @Json(name = "results")
    val results: List<Video>
)

data class Video(
    @Json(name = "id")
    val id: String,
    @Json(name = "key")
    val key: String,
    @Json(name = "name")
    val name: String,
    @Json(name = "site")
    val site: String,
    @Json(name = "size")
    val size: Int,
    @Json(name = "type")
    val type: String
)
