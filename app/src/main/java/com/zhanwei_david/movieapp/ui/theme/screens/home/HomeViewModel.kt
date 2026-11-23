package com.zhanwei_david.movieapp.ui.theme.screens.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zhanwei_david.movieapp.R
import com.zhanwei_david.movieapp.data.MissingApiKeyException
import com.zhanwei_david.movieapp.data.Movie
import com.zhanwei_david.movieapp.data.MoviesRepository
import kotlinx.coroutines.launch
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException

class HomeViewModel internal constructor(private val moviesRepository: MoviesRepository) : ViewModel() {
    constructor() : this(MoviesRepository())

    var state by mutableStateOf(UiState())
        private set

    init {
        loadMovies()
    }

    fun loadMovies() {
        // Marcar la carga antes de lanzar la corrutina evita duplicar peticiones al reintentar.
        if (state.isLoading) return
        state = UiState(isLoading = true)
        viewModelScope.launch {
            state = try {
                UiState(movies = moviesRepository.fetchPopularMovies())
            } catch (_: MissingApiKeyException) {
                UiState(errorMessage = R.string.movies_missing_key)
            } catch (error: HttpException) {
                val message = when (error.code()) {
                    401, 403 -> R.string.movies_auth_error
                    else -> R.string.movies_server_error
                }
                UiState(errorMessage = message)
            } catch (_: IOException) {
                UiState(errorMessage = R.string.movies_connection_error)
            } catch (_: SerializationException) {
                UiState(errorMessage = R.string.movies_response_error)
            }
        }
    }

    data class UiState(
        val isLoading: Boolean = false,
        val errorMessage: Int? = null,
        val movies: List<Movie> = emptyList()
    )
}
