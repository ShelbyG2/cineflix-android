package com.shelbyg2.cineflix.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.shelbyg2.cineflix.data.repository.MovieRepository

class ViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    private val movieRepository = MovieRepository()

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> {
                @Suppress("UNCHECKED_CAST")
                HomeViewModel(movieRepository) as T
            }
            modelClass.isAssignableFrom(SearchViewModel::class.java) -> {
                @Suppress("UNCHECKED_CAST")
                SearchViewModel(movieRepository) as T
            }
            modelClass.isAssignableFrom(MovieDetailsViewModel::class.java) -> {
                @Suppress("UNCHECKED_CAST")
                MovieDetailsViewModel(movieRepository) as T
            }
            modelClass.isAssignableFrom(WatchHistoryViewModel::class.java) -> {
                @Suppress("UNCHECKED_CAST")
                WatchHistoryViewModel(context) as T
            }
            modelClass.isAssignableFrom(VideoPlayerViewModel::class.java) -> {
                @Suppress("UNCHECKED_CAST")
                VideoPlayerViewModel(movieRepository) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
