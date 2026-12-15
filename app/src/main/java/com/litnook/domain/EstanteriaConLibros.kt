package com.litnook.domain

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation

data class EstanteriaConLibros (
    @Embedded val estanteria: Estanteria,
    @Relation(
        parentColumn = "idEstanteria",
        entityColumn = "idLibro",
        associateBy = Junction(LibroEstanteria::class)
    )
    val libros: List<Libro>
)