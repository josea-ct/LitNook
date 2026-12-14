package com.litnook.domain

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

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