package com.zhanwei_david.movieapp.data

import com.zhanwei_david.movieapp.BuildConfig

internal class MoviesRepository(
    private val api: TmdbApi = TmdbApi.create(),
    private val apiKey: String = BuildConfig.TMBD_API_KEY
) {

    suspend fun fetchPopularMovies(): List<Movie> {
        if (apiKey.isBlank()) throw MissingApiKeyException()
        // Las pantallas usan una URL completa. TMDB solo devuelve la ruta del póster.
        // el profe seoara Movie en un private fun MovieDTO.toDomainMovie
        return api.popularMovies(apiKey).results.map { movie ->
            Movie(
                id = movie.id,
                title = movie.title,
                poster = movie.posterPath?.let { "https://image.tmdb.org/t/p/w500$it" },
                description = movie.overview.orEmpty()
            )
        }
    }
}

internal class MissingApiKeyException : IllegalStateException()
