package com.litnook.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Cliente singleton de Retrofit para consumir la API de Google Books.
 *
 * Configura la URL base (`https://www.googleapis.com/books/v1/`), un interceptor de log
 * básico (`BASIC`) y el conversor JSON con Gson.
 */
object RetrofitClient {
    /** URL base del servicio REST de Google Books. */
    private const val BASE_URL = "https://www.googleapis.com/books/v1/"

    /** Interceptor para registrar cabeceras y estado básico de las peticiones HTTP. */
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BASIC
    }

    /** Cliente HTTP configurado con el interceptor de depuración. */
    private val httpClient =  OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    /**
     * Instancia perezosa (*lazy*) del servicio [GoogleBooksApi] lista para realizar peticiones.
     */
    val api: GoogleBooksApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(httpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GoogleBooksApi::class.java)
    }
}