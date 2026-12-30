package com.zhanwei_david.movieapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.zhanwei_david.movieapp.ui.screens.detail.DetailScreen
import com.zhanwei_david.movieapp.ui.screens.detail.DetailViewModel
import com.zhanwei_david.movieapp.ui.theme.MovieAppTheme

class DetailActivity : ComponentActivity() {
    companion object {
        const val EXTRA_MOVIE_ID = "movie_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val movieId = intent.getIntExtra(EXTRA_MOVIE_ID, -1)
        if (movieId <= 0) {
            finish()
            return
        }

        enableEdgeToEdge()
        setContent {
            MovieAppTheme {
                // El ViewModel conserva la ficha al girar el dispositivo.
                val model = viewModel<DetailViewModel> { DetailViewModel(movieId) }
                DetailScreen(
                    state = model.state,
                    onBack = ::finish,
                    onFav = model::toggleFavorite,
                    onRetry = model::loadDetail
                )
            }
        }
    }
}
