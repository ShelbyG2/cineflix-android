package com.shelbyg2.cineflix.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.shelbyg2.cineflix.data.models.WatchHistoryItem
import kotlinx.coroutines.flow.Flow

@Dao
interface WatchHistoryDao {
    @Query("SELECT * FROM watch_history ORDER BY timestamp DESC")
    fun getAllWatchHistory(): Flow<List<WatchHistoryItem>>

    @Query("SELECT * FROM watch_history WHERE isFavorite = 1 ORDER BY timestamp DESC")
    fun getFavorites(): Flow<List<WatchHistoryItem>>

    @Query("SELECT * FROM watch_history WHERE movieId = :movieId")
    suspend fun getWatchHistoryItem(movieId: Int): WatchHistoryItem?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWatchHistoryItem(item: WatchHistoryItem)

    @Query("UPDATE watch_history SET isFavorite = :isFavorite WHERE movieId = :movieId")
    suspend fun updateFavoriteStatus(movieId: Int, isFavorite: Boolean)

    @Delete
    suspend fun deleteWatchHistoryItem(item: WatchHistoryItem)

    @Query("DELETE FROM watch_history WHERE movieId = :movieId")
    suspend fun deleteWatchHistoryItemById(movieId: Int)

    @Query("DELETE FROM watch_history")
    suspend fun clearWatchHistory()
}
