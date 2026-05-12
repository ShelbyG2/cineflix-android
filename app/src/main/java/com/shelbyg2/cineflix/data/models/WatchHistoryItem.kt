package com.shelbyg2.cineflix.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "watch_history")
data class WatchHistoryItem(
    @PrimaryKey
    val movieId: Int,
    val title: String,
    val posterPath: String?,
    val timestamp: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false
)
