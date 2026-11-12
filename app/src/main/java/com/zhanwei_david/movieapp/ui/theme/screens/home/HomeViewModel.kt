package com.zhanwei_david.movieapp.ui.theme.screens.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zhanwei_david.movieapp.data.Movie
import com.zhanwei_david.movieapp.data.MoviesRepository
import com.zhanwei_david.movieapp.data.movies
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class HomeViewModel : ViewModel() {

    // opcion 1
    //private val _uiState = MutableStateFlow<UiState>(UiState())
    //val uiState: StateFlow<UiState> = _uiState

    // opcion 2
    var state by mutableStateOf(UiState())
        private set

    private val moviesRepository = MoviesRepository()

    init {
        viewModelScope.launch {
            state = UiState(isLoading = true)
            state = UiState(movies = moviesRepository.fetchPopularMovies())
        }
    }

    data class UiState (
        val isLoading: Boolean = false,
        val errorMessage: String? = null,
        val movies: List<Movie> = emptyList()
    )
}
