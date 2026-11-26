package com.zhanwei_david.movieapp.data.remote

import com.zhanwei_david.movieapp.data.remote.PopularMoviesResponse
import retrofit2.http.GET
import retrofit2.http.Query

internal interface TmdbApi {

    @GET("movie/popular")
    suspend fun popularMovies(
        @Query("api_key") apiKey: String,
        @Query("language") language: String = "es-ES"
    ): PopularMoviesResponse
}

/*
//Algo de clase para meter a la URL al final
@GET("/popular/{username}")
fun getUser(@Path("username") username: String?)
*/