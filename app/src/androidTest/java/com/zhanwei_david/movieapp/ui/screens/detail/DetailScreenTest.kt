package com.zhanwei_david.movieapp.ui.screens.detail

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.platform.app.InstrumentationRegistry
import com.zhanwei_david.movieapp.R
import com.zhanwei_david.movieapp.data.remote.PopularMoviesResponse
import com.zhanwei_david.movieapp.data.remote.TmdbApi
import com.zhanwei_david.movieapp.data.remote.TmdbDetail
import com.zhanwei_david.movieapp.data.remote.TvListResponse
import com.zhanwei_david.movieapp.data.repository.MoviesRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import java.io.IOException

class DetailScreenTest {
    @get:Rule
    val compose = createComposeRule()

    @Test
    fun retryLoadsSelectedMovieAndButtonsToggleFavoriteAndGoBack() {
        val requestedIds = mutableListOf<Int>()
        // Simulamos un fallo de conexión para recorrer el reintento sin depender de TMDB.
        val api = object : TmdbApi {
            override suspend fun popularMovies(apiKey: String, language: String): PopularMoviesResponse =
                error("La ficha no debe pedir la lista de películas")

            override suspend fun tvList(apiKey: String, language: String): TvListResponse =
                error("La ficha no debe pedir series")

            override suspend fun movieDetail(movieId: Int, apiKey: String, language: String): TmdbDetail {
                requestedIds.add(movieId)
                if (requestedIds.size == 1) throw IOException()
                return TmdbDetail(movieId, "Solaris", overview = "Un viaje", budget = 0L,
                    voteAverage = 7.8, originalLanguage = "ru")
            }
        }
        val model = compose.runOnUiThread { DetailViewModel(42, MoviesRepository(api, "test-key")) }
        var wentBack = false
        compose.setContent {
            DetailScreen(model.state, { wentBack = true }, model::toggleFavorite, model::loadDetail)
        }

        val context = InstrumentationRegistry.getInstrumentation().targetContext
        compose.onNodeWithText(context.getString(R.string.movies_connection_error)).assertIsDisplayed()
        compose.onNodeWithText(context.getString(R.string.retry)).performClick()
        compose.onNodeWithText("Solaris").assertIsDisplayed()
        compose.onNodeWithText("Un viaje").assertIsDisplayed()
        val addFavorite = compose.onNodeWithContentDescription(context.getString(R.string.add_favorite))
        addFavorite.performClick()
        compose.onNodeWithContentDescription(context.getString(R.string.remove_favorite)).performClick()
        addFavorite.assertIsDisplayed()
        compose.onNodeWithContentDescription(context.getString(R.string.back)).performClick()
        compose.runOnIdle {
            assertTrue(wentBack)
            assertEquals(listOf(42, 42), requestedIds)
        }
    }
}
