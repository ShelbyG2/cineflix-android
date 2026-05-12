package com.shelbyg2.cineflix.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shelbyg2.cineflix.data.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ============================================================
 * VIDEO PLAYER VIEW MODEL - Custom Streaming API
 * ============================================================
 *
 * This ViewModel fetches video URLs from your custom streaming API
 * TODO: Update to use your custom streaming service
 */
class VideoPlayerViewModel(
    private val movieRepository: MovieRepository
) : ViewModel() {

    private val _videoUrl = MutableStateFlow<String?>(null)
    val videoUrl: StateFlow<String?> = _videoUrl.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    /**
     * Load video URL from custom streaming API
     *
     * TODO: Update this to use your custom API
     * Current flow:
     * 1. Calls movieRepository.getStreamingUrl(contentId)
     * 2. Returns the direct video URL from your API
     * 3. URL is set to _videoUrl StateFlow
     * 4. VideoPlayerScreen observes and plays the video
     */
    fun loadVideoUrl(contentId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            val result = movieRepository.getStreamingUrl(contentId)

            result.onSuccess { url ->
                _videoUrl.value = url
                _isLoading.value = false
            }

            result.onFailure { exception ->
                _error.value = exception.message ?: "Failed to load video"
                _isLoading.value = false
            }
        }
    }

    fun clearError() {
        _error.value = null
    }
}

// ============================================================
// EXTENSION FUNCTIONS FOR RESULT<T>
// ============================================================

inline fun <T> Result<T>.onSuccess(action: (value: T) -> Unit): Result<T> {
    if (isSuccess) action(getOrNull()!!)
    return this
}

inline fun <T> Result<T>.onFailure(action: (exception: Throwable) -> Unit): Result<T> {
    if (isFailure) action(exceptionOrNull()!!)
    return this
}
