package com.litnook.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Cliente Retrofit para consultar el catálogo de la API externa de Google Books
 * (`https://www.googleapis.com/books/v1/`.
 */
interface GoogleBooksApi {

    /**
     * Busca volúmenes en Google Books a partir de una consulta textual o ISBN.
     *
     * @param consulta Cadena de búsqueda (por ejemplo, título, autor o `isbn:{codigo}`).
     * @param maxResults Número máximo de resultados a devolver por petición (por defecto `20`).
     * @param apiKey Clave de acceso del proyecto en Google Cloud.
     * @return Respuesta [BookResponseDto] con los volúmenes coincidentes.
     */
    @GET("volumes")
    suspend fun buscarLibros(
        @Query("q") consulta: String,
        @Query("maxResults") maxResults: Int = 20,
        @Query("key") apiKey: String
    ): BookResponseDto
}