package com.zhanwei_david.movieapp.ui.theme.screens.home

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.platform.app.InstrumentationRegistry
import com.zhanwei_david.movieapp.R
import com.zhanwei_david.movieapp.data.remote.PopularMoviesResponse
import com.zhanwei_david.movieapp.data.remote.TmdbApi
import com.zhanwei_david.movieapp.data.remote.TmdbDetail
import com.zhanwei_david.movieapp.data.remote.TmdbMovie
import com.zhanwei_david.movieapp.data.remote.TmbdSerie
import com.zhanwei_david.movieapp.data.remote.TvListResponse
import com.zhanwei_david.movieapp.data.repository.MoviesRepository
import com.zhanwei_david.movieapp.data.repository.TvListRepository
import com.zhanwei_david.movieapp.ui.screens.home.HomeScreen
import com.zhanwei_david.movieapp.ui.screens.home.HomeViewModel
import kotlinx.coroutines.CompletableDeferred
import java.io.IOException
import org.junit.Rule
import org.junit.Test

class HomeScreenTest {
    // Estas pruebas se quedan en la lista. Una petición de detalle sería inesperada.
    private interface HomeTestApi : TmdbApi {
        override suspend fun movieDetail(movieId: Int, apiKey: String, language: String): TmdbDetail =
            error("La pantalla de inicio no debe cargar una ficha")
    }

    @get:Rule
    val compose = createComposeRule()

    @Test
    fun seriesRemainsVisibleWhileMoviesLoadAndAfterTheyFail() {
        // Controlamos cuándo acaba la carga para probar el selector en ambos estados.
        val response = CompletableDeferred<PopularMoviesResponse>()
        val api = object : HomeTestApi {
            override suspend fun popularMovies(apiKey: String, language: String) = response.await()
            override suspend fun tvList(apiKey: String, language: String) =
                TvListResponse(listOf(TmbdSerie(7, "La serie de prueba")))
        }
        val viewModel = compose.runOnUiThread {
            HomeViewModel(MoviesRepository(api, "test-key"), TvListRepository(api, "test-key"))
        }
        compose.setContent { HomeScreen(viewModel, onMovieClick = {}) }

        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val series = compose.onNodeWithText(context.getString(R.string.category_series))
        val movies = compose.onNodeWithText(context.getString(R.string.category_movies))
        val seriesTitle = compose.onNodeWithText("La serie de prueba")
        val error = compose.onNodeWithText(context.getString(R.string.movies_connection_error))

        series.performClick()
        seriesTitle.assertIsDisplayed()
        compose.runOnIdle { response.completeExceptionally(IOException()) }
        seriesTitle.assertIsDisplayed()
        movies.performClick()
        error.assertIsDisplayed()
        series.performClick()
        seriesTitle.assertIsDisplayed()
    }

    @Test
    fun retryAfterConnectionFailureDisplaysMovies() {
        // El primer intento falla y el segundo funciona sin depender de Internet.
        val api = object : HomeTestApi {
            var attempts = 0

            override suspend fun tvList(apiKey: String, language: String): TvListResponse =
                error("La pestaña de películas no debe pedir series")

            override suspend fun popularMovies(apiKey: String, language: String): PopularMoviesResponse {
                attempts++
                if (attempts == 1) throw IOException()
                return PopularMoviesResponse(listOf(TmdbMovie(42, "Solaris")))
            }
        }
        val viewModel = compose.runOnUiThread {
            HomeViewModel(MoviesRepository(api, "test-key"), TvListRepository(api, "test-key"))
        }
        compose.setContent { HomeScreen(viewModel, onMovieClick = {}) }

        val context = InstrumentationRegistry.getInstrumentation().targetContext
        compose.onNodeWithText(context.getString(R.string.movies_connection_error)).assertIsDisplayed()
        compose.onNodeWithText(context.getString(R.string.retry)).performClick()
        compose.onNodeWithText("Solaris").assertIsDisplayed()
    }
}
