package com.zhanwei_david.movieapp.ui.theme.screens.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zhanwei_david.movieapp.ui.theme.Movie
import com.zhanwei_david.movieapp.ui.theme.movies
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class HomeViewModel : ViewModel() {

    // opcion 1
    //private val _uiState = MutableStateFlow<UiState>(UiState())
    //val uiState: StateFlow<UiState> = _uiState

    // opcion 2
    var state by mutableStateOf(UiState())
        private set

    init {
        viewModelScope.launch {
            state = UiState(isLoading = true)
            delay(3000) //placeholder de carga inexistente
            state = UiState(movies = movies)

        }
    }

    data class UiState (
        val isLoading: Boolean = false,
        val errorMessage: String? = null,
        val movies: List<Movie> = emptyList()
    )
}
