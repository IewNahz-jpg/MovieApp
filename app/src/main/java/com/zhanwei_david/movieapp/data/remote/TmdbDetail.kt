package com.zhanwei_david.movieapp.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class TmdbDetail(
    val id: Int,
    val name: String,

    @SerialName("backdrop_path")
    val backDropPath: String? = null,

    val overview: String? = null,
    val budget: Long,
    val ogLanguage: String
)