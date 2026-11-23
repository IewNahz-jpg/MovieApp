package com.zhanwei_david.movieapp.data

import com.zhanwei_david.movieapp.BuildConfig
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

class MoviesRepository {

    suspend fun fetchPopularMovies(): List<Movie>{
        val apiKey = BuildConfig.TMBD_API_KEY
        delay(3000.milliseconds) //placeholder de carga inexistente
        return movies
    }
}