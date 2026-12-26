package com.litnook.data.local

import com.litnook.domain.Estanteria
import com.litnook.domain.Libro
import com.litnook.domain.LibroEstanteria
import com.litnook.domain.Mascota
import com.litnook.domain.Reto
import com.litnook.domain.SesionLectura

/**
 * Contenedor para la copia de seguridad en formato JSON
 *
 * Incluye la versión del formato para facilitar futuras migraciones si el esquema
 * de Room cambia o se realiza el port a otra plataforma.
 */
data class BackUpData (
    val version: Int = 1,
    val fechaExportacion: Long = System.currentTimeMillis(),
    val libros:  List<Libro> = emptyList(),
    val estanterias: List<Estanteria> = emptyList(),
    val libroEstanteria: List<LibroEstanteria> = emptyList(),
    val sesiones: List<SesionLectura> = emptyList(),
    val mascota: Mascota? = null,
    val retos: List<Reto> = emptyList()
)