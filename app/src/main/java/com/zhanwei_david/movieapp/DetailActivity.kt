package com.zhanwei_david.movieapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import com.zhanwei_david.movieapp.ui.screens.home.HomeScreen
import com.zhanwei_david.movieapp.ui.theme.MovieAppTheme

class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val movieId = intent.getIntExtra("movie_id",-1)

        enableEdgeToEdge()
        setContent {
            MovieAppTheme {
                // Muestra la pantalla de details; HomeScreen gestiona su Scaffold y ViewModel.
                Surface{
                    Text("Detail Text")
                }
            }
        }
    }
}

