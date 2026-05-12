package com.shelbyg2.cineflix.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shelbyg2.cineflix.data.models.WatchHistoryItem
import com.shelbyg2.cineflix.data.repository.WatchHistoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WatchHistoryViewModel(context: Context) : ViewModel() {
    private val watchHistoryRepository = WatchHistoryRepository(context)

    val watchHistory: Flow<List<WatchHistoryItem>> = watchHistoryRepository.getAllWatchHistory()
    val favorites: Flow<List<WatchHistoryItem>> = watchHistoryRepository.getFavorites()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun addToWatchHistory(movieId: Int, title: String, posterPath: String?) {
        viewModelScope.launch {
            try {
                val item = WatchHistoryItem(
                    movieId = movieId,
                    title = title,
                    posterPath = posterPath,
                    isFavorite = false
                )
                watchHistoryRepository.addToWatchHistory(item)
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to add to watch history"
            }
        }
    }

    fun toggleFavorite(movieId: Int, isFavorite: Boolean) {
        viewModelScope.launch {
            try {
                watchHistoryRepository.toggleFavorite(movieId, isFavorite)
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to update favorite status"
            }
        }
    }

    fun removeFromWatchHistory(movieId: Int) {
        viewModelScope.launch {
            try {
                watchHistoryRepository.removeFromWatchHistory(movieId)
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to remove from watch history"
            }
        }
    }

    fun clearWatchHistory() {
        viewModelScope.launch {
            try {
                watchHistoryRepository.clearWatchHistory()
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to clear watch history"
            }
        }
    }
}
