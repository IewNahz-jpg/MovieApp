package com.zhanwei_david.movieapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

internal interface TmdbApi {

    @GET("movie/popular")
    suspend fun popularMovies(
        @Query("api_key") apiKey: String,
        @Query("language") language: String = "es-ES"
    ): PopularMoviesResponse

    @GET("discover/tv")
    suspend fun tvList(
        @Query("api_key") apiKey: String,
        @Query("language") language: String = "es-ES"
    ): TvListResponse

    @GET("/movie/{movie_id}")
    suspend fun MovieDetail(
        @Query("api_key") apiKey: String,
        @Query("language") language: String = "es-ES",
        @Path("movie_id") movieId: Int
    ): TmdbDetail

}

/*
//Algo de clase para meter a la URL al final
// para no hardcodear queries del url

@GET("/popular/{username}")
fun getUser(
@Path("username") username: String?
)
*/

/*

@Body user: user
 */