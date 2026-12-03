package com.zhanwei_david.movieapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import com.zhanwei_david.movieapp.data.model.Movie
import com.zhanwei_david.movieapp.ui.theme.MovieAppTheme
import com.zhanwei_david.movieapp.ui.screens.home.HomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MovieAppTheme {
                // Muestra la pantalla de peliculas; HomeScreen gestiona su Scaffold y ViewModel.
                Surface {
                HomeScreen(
                    onMovieClick = { movie ->
                        navigationToDetailScreen(movie)
                    })
                }
            }
        }
    }


    private fun navigationToDetailScreen(movie: Movie) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("movie_id",movie.id)
        startActivity(intent)

    }
}

