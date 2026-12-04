package com.zhanwei_david.movieapp.data

import com.sun.net.httpserver.HttpServer
import com.zhanwei_david.movieapp.data.model.Detail
import com.zhanwei_david.movieapp.data.model.Movie
import com.zhanwei_david.movieapp.data.model.Serie
import com.zhanwei_david.movieapp.data.remote.RetrofitClient
import com.zhanwei_david.movieapp.data.repository.MoviesRepository
import com.zhanwei_david.movieapp.data.repository.TvListRepository
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import retrofit2.HttpException
import java.net.InetSocketAddress
import java.net.URI
import java.util.concurrent.LinkedBlockingQueue

class MoviesRepositoryTest {
    // El servidor local permite probar Retrofit, la ruta y el JSON con una clave ficticia.
    private val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
    private val requests = LinkedBlockingQueue<URI>()
    private val api = RetrofitClient.create("http://127.0.0.1:${server.address.port}/3/")
    private val repository = MoviesRepository(api, "test-key")

    private fun respondWith(status: Int, json: String) {
        server.createContext("/") { exchange ->
            requests.add(exchange.requestURI)
            val bytes = json.toByteArray()
            exchange.responseHeaders.add("Content-Type", "application/json")
            exchange.sendResponseHeaders(status, bytes.size.toLong())
            exchange.responseBody.use { it.write(bytes) }
        }
        server.start()
    }

    @After
    fun stopServer() {
        server.stop(0)
    }

    @Test
    fun seriesReadNameAndPosterFromDiscoverTv() = runBlocking {
        // La respuesta usa los nombres de TMDB para detectar errores de deserialización.
        respondWith(200, """{"results":[{"id":17,"name":"Horizonte","poster_path":"/tv.jpg"}]}""")
        val series = TvListRepository(api, "test-key").fetchTvList()
        assertEquals(listOf(Serie(17, "Horizonte", "https://image.tmdb.org/t/p/w500/tv.jpg", "")), series)
        assertEquals("/3/discover/tv", requests.remove().path)
    }

    @Test
    fun popularMoviesUsesConfiguredKeyAndMapsResultsInOrder() = runBlocking {
        respondWith(200, """
            {"page":1,"results":[
                {"id":42,"title":"Solaris","overview":"Un viaje","poster_path":"/film.jpg","vote_average":8},
                {"id":7,"title":"Sin póster","poster_path":null}
            ]}
        """.trimIndent())

        assertEquals(
            listOf(
                Movie(42, "Solaris", "https://image.tmdb.org/t/p/w500/film.jpg", "Un viaje"),
                Movie(7, "Sin póster", null, "")
            ),
            repository.fetchPopularMovies()
        )
        val request = requests.remove()
        assertEquals("/3/movie/popular", request.path)
        assertEquals(setOf("api_key=test-key", "language=es-ES"), request.query.split("&").toSet())
    }

    @Test
    fun detailRequestsSelectedMovieAndReadsTmdbFields() = runBlocking {
        // El servidor registra la URL completa para detectar si se pierde la versión de la API.
        respondWith(200, """
            {"id":42,"title":"Solaris","overview":"Un viaje","backdrop_path":"/space.jpg",
             "budget":1000000,"original_language":"ru","vote_average":7.8}
        """.trimIndent())

        assertEquals(
            Detail(42, "Solaris", "https://image.tmdb.org/t/p/w780/space.jpg", "Un viaje", 1000000L, 7.8, "ru", false),
            repository.fetchMovieDetail(42)
        )
        val request = requests.remove()
        assertEquals("/3/movie/42", request.path)
        assertEquals(setOf("api_key=test-key", "language=es-ES"), request.query.split("&").toSet())
    }

    @Test
    fun invalidKeyPropagatesUnauthorizedResponse() {
        respondWith(401, """{"status_code":7}""")
        val error = assertThrows(HttpException::class.java) {
            runBlocking { repository.fetchPopularMovies() }
        }
        assertEquals(401, error.code())
    }
}
