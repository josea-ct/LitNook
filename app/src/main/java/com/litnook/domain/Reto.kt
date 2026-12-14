package com.litnook.domain

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (tableName = "reto")
data class Reto (
    @PrimaryKey (autoGenerate = true)
    val idReto: Int = 0,
    val titulo: String,
    val tipoMeta: String = TIPO_LIBROS,
    val objetivoCantidad: Int,
    val progresoActual: Int = 0,
    val fechaInicio: Long = System.currentTimeMillis(),
    val fechaFin: Long,
    val completado: Boolean = false
) {
    companion object {
        const val TIPO_LIBROS = "LIBROS"
        const val TIPO_PAGINAS = "PAGINA"
    }
}