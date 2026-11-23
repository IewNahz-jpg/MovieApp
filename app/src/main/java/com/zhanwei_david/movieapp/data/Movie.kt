package com.zhanwei_david.movieapp.data
data class Movie(
    val id: Int,
    val title: String,
    val poster: String?,
    val description: String
)

// Datos de muestra para las vistas previas de Android Studio.
val movies = (1..20).map { i ->
    Movie(
        id = i,
        title = "Movie $i",
        poster = "https://picsum.photos/200/300?id=$i",
        description = "prueba descripcion"
    )
}
