package com.litnook.data.remote

import com.litnook.domain.Libro

/**
 * Convierte un objeto de transferencia remoto [VolumeDto] (respuesta de Google Books API)
 * en una entidad de dominio [Libro] lista para persistirse en Room.
 *
 * Prioriza el identificador `ISBN_13`, recurre a `ISBN_10` si existe y normaliza la URL de
 * portada a `https://` cuando el servicio devuelve `http://`. Si faltan metadatos básicos,
 * asigna valores por defecto y deja el libro en estado [Libro.ESTADO_POR_LEER].
 *
 * @receiver DTO del volumen devuelto por la API de Google Books.
 * @return Instancia de [Libro] mapeada y preparada para la biblioteca local.
 */
fun VolumeDto.toLibro(): Libro {
    val info = this.volumeInfo

    val isbn = info?.industryIdentifiers
        ?.firstOrNull { it.type == "ISBN_13" }
        ?.identifier
        ?: info?.industryIdentifiers
            ?.firstOrNull { it.type == "ISBN_10" }
            ?.identifier
        ?: ""

    val portadaRaw = info?.imageLinks?.thumbnail ?: info?.imageLinks?.smallThumbnail
    val portadaSegura = portadaRaw?.replace("http://", "https://")

    return Libro(
        googleBookId = this.id,
        isbn = isbn,
        titulo = info?.title ?: "Sin titulo",
        autor = info?.authors?.joinToString(", ") ?: "Autor desconocido",
        portadaUrl = portadaSegura,
        paginasTotales = info?.pageCount ?: 0,
        paginasLeidas = 0,
        estadoLectura = Libro.ESTADO_POR_LEER
    )
}