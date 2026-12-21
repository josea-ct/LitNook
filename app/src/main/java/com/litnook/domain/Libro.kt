package com.litnook.domain

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (tableName = "libros")
data class Libro(
    @PrimaryKey(autoGenerate = true)
    val idLibro: Int = 0,
    val googleBookId: String? = null,
    val isbn: String = "",
    val titulo: String,
    val autor: String,
    val portadaUrl: String? = null,
    val paginasTotales: Int = 0,
    val paginasLeidas: Int = 0,
    val estadoLectura: String = ESTADO_POR_LEER,
    val valoracion: Float = 0f,
    val fechaAgregado: Long = System.currentTimeMillis()
) {
    companion object {
        const val ESTADO_POR_LEER = "POR_LEER"
        const val ESTADO_LEIDO = "LEIDO"
        const val ESTADO_LEYENDO = "LEYENDO"
    }
}