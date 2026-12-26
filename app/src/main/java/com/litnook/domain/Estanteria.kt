package com.litnook.domain

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Representa una estantería personalizada persistida en la tabla `estanteria`.
 *
 * Permite agrupar libros en colecciones temáticas (por ejemplo, "Favoritos" o "Fantasía")
 * mediante la relación N:M gestionada en `LibroEstanteria`.
 *
 * @property idEstanteria Identificador único autogenerado de la estantería.
 * @property nombre Nombre visible de la estantería.
 * @property colorIcono Identificador o código de color asociado al icono (temporal, pendiente de unificar con la vista).
 */
@Entity(tableName = "estanteria")
data class Estanteria (
    @PrimaryKey(autoGenerate = true)
    val idEstanteria: Int = 0,
    val nombre: String,
    val colorIcono: String  // placeholder
)