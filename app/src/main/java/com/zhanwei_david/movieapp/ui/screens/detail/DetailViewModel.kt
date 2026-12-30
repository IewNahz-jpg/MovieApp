package com.zhanwei_david.movieapp.ui.screens.detail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zhanwei_david.movieapp.R
import com.zhanwei_david.movieapp.data.repository.MissingApiKeyException
import com.zhanwei_david.movieapp.data.repository.MoviesRepository
import kotlinx.coroutines.launch
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException

internal class DetailViewModel(
    private val movieId: Int,
    private val repository: MoviesRepository = MoviesRepository()
) : ViewModel() {
    var state by mutableStateOf<DetailState>(DetailState.Loading)
        private set

    init {
        loadDetail()
    }

    // Solo se inicia una petición al abrir la ficha o al reintentar tras un error.
    fun loadDetail() {
        state = DetailState.Loading
        viewModelScope.launch {
            state = try {
                DetailState.Ready(repository.fetchMovieDetail(movieId))
            } catch (_: MissingApiKeyException) {
                DetailState.Error(R.string.movies_missing_key)
            } catch (error: HttpException) {
                val message = when (error.code()) {
                    401, 403 -> R.string.movies_auth_error
                    else -> R.string.movies_server_error
                }
                DetailState.Error(message)
            } catch (_: IOException) {
                DetailState.Error(R.string.movies_connection_error)
            } catch (_: SerializationException) {
                DetailState.Error(R.string.movies_response_error)
            }
        }
    }

    fun toggleFavorite() {
        val detail = (state as? DetailState.Ready)?.detail ?: return
        // Una copia hace visible el cambio a Compose y lo conserva mientras viva la ficha.
        state = DetailState.Ready(detail.copy(favorite = !detail.favorite))
    }
}

