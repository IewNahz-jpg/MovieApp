package com.zhanwei_david.movieapp.ui.preview

import com.zhanwei_david.movieapp.data.model.Movie

// Datos de muestra para las vistas previas de Android Studio.
val movies = (1..20).map { i ->
    Movie(
        id = i,
        title = "Movie $i",
        poster = "https://picsum.photos/200/300?id=$i",
        description = "prueba descripcion"
    )
}