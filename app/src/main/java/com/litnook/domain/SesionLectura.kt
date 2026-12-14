package com.litnook.domain

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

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