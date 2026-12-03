package com.zhanwei_david.movieapp.data.remote

import com.zhanwei_david.movieapp.BuildConfig
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

internal object RetrofitClient {

    // Retrofit comparte este cliente para enviar la cabecera de Android en cada petición.
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain
                .request()
                .newBuilder()
                .addHeader("OS", "Android")
                .addHeader("Version", BuildConfig.VERSION_CODE.toString())
                .build()
            chain.proceed(request)
        }
        .build()

    fun create(
        baseUrl: String = "https://api.themoviedb.org/3/"
    ): TmdbApi {
        val json = Json { ignoreUnknownKeys = true }

        return Retrofit.Builder()
            .client(okHttpClient)
            .baseUrl(baseUrl)
            .addConverterFactory(
                json.asConverterFactory("application/json".toMediaType())
            )
            .build()
            .create(TmdbApi::class.java)

    }
}
