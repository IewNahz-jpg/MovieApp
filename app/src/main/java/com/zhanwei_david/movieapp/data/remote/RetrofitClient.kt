package com.zhanwei_david.movieapp.data.remote

import com.zhanwei_david.movieapp.BuildConfig
import kotlinx.serialization.json.Json
import okhttp3.Interceptor
import okhttp3.Response
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create

internal object RetrofitClient {

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(::modifyRequest)
        .build()

    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.themoviedb.org/3/")
        .client(okHttpClient)
        .addConverterFactory(
            json.asConverterFactory("application/json".toMediaType())
        )
        .build()

    val service: TmdbApi = retrofit.create()
}

private fun modifyRequest(chain: Interceptor.Chain): Response {

    val originalRequest = chain.request()

    val url = originalRequest.url.newBuilder()
        .addQueryParameter("api_key", BuildConfig.TMBD_API_KEY)
        .build()

    val request = originalRequest.newBuilder()
        .url(url)
        .addHeader("OS", "Android")
        .addHeader("Version", BuildConfig.VERSION_CODE.toString())
        .build()

    return chain.proceed(request)
}