package com.litnook.data.remote

import com.litnook.domain.Libro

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
        estadoLectura = "POR_LEER"
    )
}