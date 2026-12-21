package com.litnook.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface GoogleBooksApi {
    @GET("volumes")
    suspend fun buscarLibros(
        @Query("q") consulta: String,
        @Query("maxResults") maxResults: Int = 20,
        @Query("key") apiKey: String
    ): BookResponseDto
}