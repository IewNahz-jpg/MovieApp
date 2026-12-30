package com.zhanwei_david.movieapp.data.repository

import com.zhanwei_david.movieapp.BuildConfig
import com.zhanwei_david.movieapp.data.model.Detail
import com.zhanwei_david.movieapp.data.model.Movie
import com.zhanwei_david.movieapp.data.remote.RetrofitClient
import com.zhanwei_david.movieapp.data.remote.TmdbApi

internal class MoviesRepository(
    private val api: TmdbApi = RetrofitClient.service,

) {

    suspend fun fetchPopularMovies(): List<Movie> {


        // Las pantallas usan una URL completa.
        // TMDB solo devuelve la ruta del póster.
        return api.popularMovies().results.map { movie ->
            Movie(
                id = movie.id,
                title = movie.title,
                poster = movie.posterPath?.let {
                    "https://image.tmdb.org/t/p/w500$it"
                },
                description = movie.overview.orEmpty()
            )
        }
    }

    suspend fun fetchMovieDetail(movieId: Int): Detail {


        val detail = api.movieDetail(
            movieId = movieId
        )

        return Detail(
            id = detail.id,
            name = detail.title,
            backdrop = detail.backdropPath?.let {
                "https://image.tmdb.org/t/p/w780$it"
            },
            description = detail.overview.orEmpty(),
            budget = detail.budget,
            stars = detail.voteAverage,
            originalLanguage = detail.originalLanguage,
            favorite = false
        )
    }
}

internal class MissingApiKeyException : IllegalStateException()
