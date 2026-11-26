package com.zhanwei_david.movieapp.ui.screens.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zhanwei_david.movieapp.R
import com.zhanwei_david.movieapp.data.repository.MissingApiKeyException
import com.zhanwei_david.movieapp.data.repository.MoviesRepository
import com.zhanwei_david.movieapp.data.repository.TvListRepository
import kotlinx.coroutines.launch
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException

enum class HomeCategory {
    Movies,
    Series
}
class HomeViewModel internal constructor(
    private val moviesRepository: MoviesRepository,
    private val seriesRepository: TvListRepository
) : ViewModel() {

    constructor() : this(MoviesRepository(), TvListRepository())

    // Cada pestaña conserva sus resultados aunque termine antes la petición de la otra.
    private val categoryStates = mutableStateMapOf<HomeCategory, UiState>()

    var selectedCategory by mutableStateOf(HomeCategory.Movies)
        private set

    val state: UiState
        get() = categoryStates.getValue(selectedCategory)

    init {
        selectCategory(HomeCategory.Movies)
    }

    fun selectCategory(category: HomeCategory) {
        selectedCategory = category
        if (category !in categoryStates) loadCategory(category)
    }

    fun retry() = loadCategory(selectedCategory)

    private fun loadCategory(category: HomeCategory) {
        if (categoryStates[category]?.isLoading == true) return
        categoryStates[category] = UiState(isLoading = true)

        viewModelScope.launch {
            categoryStates[category] = try {
                when (category) {
                    HomeCategory.Movies -> UiState(movies = moviesRepository.fetchPopularMovies())
                    HomeCategory.Series -> UiState(series = seriesRepository.fetchTvList())
                }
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
}
