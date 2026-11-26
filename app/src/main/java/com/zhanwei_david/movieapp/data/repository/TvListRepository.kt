package com.zhanwei_david.movieapp.data.repository

import com.zhanwei_david.movieapp.BuildConfig
import com.zhanwei_david.movieapp.data.model.Serie
import com.zhanwei_david.movieapp.data.remote.RetrofitClient
import com.zhanwei_david.movieapp.data.remote.TmdbApi

internal class TvListRepository(
    private val api: TmdbApi = RetrofitClient.create(),
    private val apiKey: String = BuildConfig.TMBD_API_KEY
) {

    suspend fun fetchTvList(): List<Serie> {
        if (apiKey.isBlank()) throw MissingApiKeyException()

        // Las pantallas usan una URL completa.
        // TMDB solo devuelve la ruta del póster.
        return api.tvList(apiKey).results.map { serie ->
            Serie(
                id = serie.id,
                title = serie.title,
                poster = serie.posterPath?.let {
                    "https://image.tmdb.org/t/p/w500$it"
                },
                description = serie.overview.orEmpty()
            )
        }
    }
}
