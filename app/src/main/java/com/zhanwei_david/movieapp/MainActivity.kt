package com.zhanwei_david.movieapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.zhanwei_david.movieapp.ui.theme.MovieAppTheme
import com.zhanwei_david.movieapp.ui.screens.home.HomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MovieAppTheme {
                // Muestra la pantalla de peliculas; HomeScreen gestiona su Scaffold y ViewModel.
                HomeScreen(
                    onMovieClick = { movie ->
                        Toast.makeText(
                            this,
                            "Movie clicked: ${movie.title}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                )
            }
        }
    }
}

