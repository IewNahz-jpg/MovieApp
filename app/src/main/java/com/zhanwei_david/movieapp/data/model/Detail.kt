package com.zhanwei_david.movieapp.data.model

data class Detail(
    val id: Int,
    val name: String,
    val backdrop: String?,
    val description: String,
    val budget: Long,
    val stars: Double,
    val originalLanguage: String,
    val favorite: Boolean
)
