package com.litnook.domain

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

/**
 * Entidad intermedia que resuelve la relación N:M entre [Libro] y [Estanteria].
 *
 * Utiliza una clave primaria compuesta (`idLibro`, `idEstanteria`) y elimina automáticamente
 * los vínculos en cascada (`ForeignKey.CASCADE`) si se borra el libro o la estantería.
 * Incluye un índice en `idEstanteria` para optimizar las búsquedas por estantería[cite: 2].
 *
 * @property idLibro Identificador del libro asociado (clave foránea hacia [Libro]).
 * @property idEstanteria Identificador de la estantería asociada (clave foránea hacia [Estanteria]).
 */
@Entity (
    tableName = "libro_estanteria",
    primaryKeys = ["idLibro", "idEstanteria"],
    foreignKeys = [
        ForeignKey(
            entity = Libro::class,
            parentColumns = ["idLibro"],
            childColumns = ["idLibro"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Estanteria::class,
            parentColumns = ["idEstanteria"],
            childColumns = ["idEstanteria"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("idEstanteria")]
)
data class LibroEstanteria (
    val idLibro: Int,
    val idEstanteria: Int
)