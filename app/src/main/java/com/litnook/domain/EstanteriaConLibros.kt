package com.litnook.domain

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation

/**
 * Clase de relación utilizada para consultar una [Estanteria] junto con los [Libro]
 * asociados mediante la tabla intermedia [LibroEstanteria].
 *
 * No constituye una tabla independiente; se emplea como resultado de consultas anotadas
 * con `@Transaction` en el DAO.
 *
 * @property estanteria Entidad principal de la estantería.
 * @property libros Lista de libros vinculados a la estantería mediante la relación N:M.
 */
data class EstanteriaConLibros (
    @Embedded val estanteria: Estanteria,
    @Relation(
        parentColumn = "idEstanteria",
        entityColumn = "idLibro",
        associateBy = Junction(LibroEstanteria::class)
    )
    val libros: List<Libro>
)