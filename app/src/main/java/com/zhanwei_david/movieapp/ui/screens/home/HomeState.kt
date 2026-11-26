package com.zhanwei_david.movieapp.ui.screens.home

import com.zhanwei_david.movieapp.data.model.Movie
import com.zhanwei_david.movieapp.data.model.Serie

data class UiState(
    val isLoading: Boolean = false,
    val errorMessage: Int? = null,
    val movies: List<Movie> = emptyList(),
    val series: List<Serie> = emptyList()
)