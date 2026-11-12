package com.zhanwei_david.movieapp.data

import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

class MoviesRepository {

    suspend fun fetchPopularMovies(): List<Movie>{
        delay(3000.milliseconds) //placeholder de carga inexistente
        return movies
    }
}