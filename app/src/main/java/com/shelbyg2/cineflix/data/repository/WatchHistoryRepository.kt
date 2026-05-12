package com.shelbyg2.cineflix.data.repository

import android.content.Context
import com.shelbyg2.cineflix.data.local.CineflixDatabase
import com.shelbyg2.cineflix.data.models.WatchHistoryItem
import kotlinx.coroutines.flow.Flow

class WatchHistoryRepository(context: Context) {
    private val database = CineflixDatabase.getInstance(context)
    private val dao = database.watchHistoryDao()

    fun getAllWatchHistory(): Flow<List<WatchHistoryItem>> = dao.getAllWatchHistory()

    fun getFavorites(): Flow<List<WatchHistoryItem>> = dao.getFavorites()

    suspend fun getWatchHistoryItem(movieId: Int): WatchHistoryItem? =
        dao.getWatchHistoryItem(movieId)

    suspend fun addToWatchHistory(item: WatchHistoryItem) {
        dao.insertWatchHistoryItem(item)
    }

    suspend fun toggleFavorite(movieId: Int, isFavorite: Boolean) {
        dao.updateFavoriteStatus(movieId, isFavorite)
    }

    suspend fun removeFromWatchHistory(movieId: Int) {
        dao.deleteWatchHistoryItemById(movieId)
    }

    suspend fun clearWatchHistory() {
        dao.clearWatchHistory()
    }
}
