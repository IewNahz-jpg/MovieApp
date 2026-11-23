package com.zhanwei_david.movieapp.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

internal interface TmdbApi {
    // Retrofit construye la petición y suspende la corrutina hasta recibir la respuesta.
    @GET("movie/popular")
    suspend fun popularMovies(
        @Query("api_key") apiKey: String,
        @Query("language") language: String = "es-ES"
    ): PopularMoviesResponse

    companion object {
        fun create(baseUrl: String = "https://api.themoviedb.org/3/"): TmdbApi {
            // TMDB envía más campos de los que necesita la cuadrícula.
            val json = Json { ignoreUnknownKeys = true }
            return Retrofit.Builder()
                .baseUrl(baseUrl)
                .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
                .build()
                .create(TmdbApi::class.java)
        }
    }
}

// Cada página de TMDB contiene una lista de películas bajo la propiedad "results".
@Serializable
internal data class PopularMoviesResponse(val results: List<TmdbMovie>)

@Serializable
internal data class TmdbMovie(
    val id: Int,
    val title: String,
    @SerialName("poster_path") val posterPath: String? = null,
    val overview: String? = null
)
