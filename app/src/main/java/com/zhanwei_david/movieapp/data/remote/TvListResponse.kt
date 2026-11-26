package com.zhanwei_david.movieapp.data.remote

import kotlinx.serialization.Serializable

@Serializable
internal data class TvListResponse(
    val results: List<TmbdSerie>
)