package com.litnook.domain

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Representa una sesión de lectura registrada en la tabla `sesion_lectura`.
 *
 * Permite almacenar el historial de actividad de lectura asociado a un [Libro] para
 * calcular estadísticas, tiempos acumulados y rachas. Si se elimina el libro padre,
 * sus sesiones se borran automáticamente en cascada (`ForeignKey.CASCADE`).
 *
 * @property idSesion Identificador único autogenerado de la sesión.
 * @property idLibro Identificador del libro al que pertenece la sesión (clave foránea hacia [Libro]).
 * @property fecha Marca de tiempo (en milisegundos) en la que se registró la sesión.
 * @property minutosLeidos Duración de la sesión expresada en minutos.
 * @property paginasAvanzadas Cantidad de páginas leídas durante la sesión.
 */
@Entity (
    tableName = "sesion_lectura",
    foreignKeys = [
        ForeignKey(
            entity = Libro::class,
            parentColumns = ["idLibro"],
            childColumns = ["idLibro"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("idLibro")]
)
data class SesionLectura (
    @PrimaryKey(autoGenerate = true)
    val idSesion: Int = 0,
    val idLibro: Int,
    val fecha: Long = System.currentTimeMillis(),
    val minutosLeidos: Int = 0,
    val paginasAvanzadas: Int = 0
)