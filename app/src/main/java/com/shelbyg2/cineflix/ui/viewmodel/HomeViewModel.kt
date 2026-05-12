package com.shelbyg2.cineflix.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shelbyg2.cineflix.data.models.Movie
import com.shelbyg2.cineflix.data.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(private val movieRepository: MovieRepository) : ViewModel() {

    private val _trendingMovies = MutableStateFlow<List<Movie>>(emptyList())
    val trendingMovies: StateFlow<List<Movie>> = _trendingMovies

    private val _popularMovies = MutableStateFlow<List<Movie>>(emptyList())
    val popularMovies: StateFlow<List<Movie>> = _popularMovies

    private val _topRatedMovies = MutableStateFlow<List<Movie>>(emptyList())
    val topRatedMovies: StateFlow<List<Movie>> = _topRatedMovies

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        loadHomeData()
    }

    fun loadHomeData() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val trending = movieRepository.getTrendingMovies()
                trending.onSuccess { searchResult ->
                    _trendingMovies.value = searchResult.results
                }.onFailure {
                    _error.value = it.message ?: "Failed to load trending movies"
                }

                val popular = movieRepository.getPopularMovies()
                popular.onSuccess { searchResult ->
                    _popularMovies.value = searchResult.results
                }.onFailure {
                    _error.value = it.message ?: "Failed to load popular movies"
                }

                val topRated = movieRepository.getTopRatedMovies()
                topRated.onSuccess { searchResult ->
                    _topRatedMovies.value = searchResult.results
                }.onFailure {
                    _error.value = it.message ?: "Failed to load top rated movies"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }
}
