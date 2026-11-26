package com.zhanwei_david.movieapp.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class TmbdSerie(
    val id: Int,
    // TMDB llama "name" al título de una serie.
    @SerialName("name") val title: String,
    @SerialName("poster_path") val posterPath: String? = null,
    val overview: String? = null
)
