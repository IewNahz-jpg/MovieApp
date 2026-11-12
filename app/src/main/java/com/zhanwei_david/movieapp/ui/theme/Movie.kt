package com.zhanwei_david.movieapp.ui.theme
data class Movie(
    val id: Int,
    val title: String,
    val poster: String,
    val description: String
)

val movies = (1..20).map { i ->
    Movie(
        id = 1,
        title = "Movie $i",
        poster = "https://picsum.photos/200/300?id=$i",
        description = "prueba descripcion"
    )
}