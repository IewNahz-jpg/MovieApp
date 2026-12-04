package com.zhanwei_david.movieapp.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class TmdbDetail(
    val id: Int,
    val title: String,

    @SerialName("backdrop_path")
    val backdropPath: String? = null,

    val overview: String? = null,
    val budget: Long,
    @SerialName("vote_average") val voteAverage: Double,
    @SerialName("original_language") val originalLanguage: String
)
