package com.litnook.domain

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Representa un reto de lectura persistido en la tabla `reto` de Room.
 *
 * Permite definir metas temporales (por ejemplo, mensuales o anuales) medidas en cantidad
 * de libros o de páginas.
 *
 * @property idReto Identificador único autogenerado de la entidad.
 * @property titulo Nombre descriptivo del reto.
 * @property tipoMeta Tipo de objetivo del reto; se recomienda usar [TIPO_LIBROS] o [TIPO_PAGINAS].
 * @property objetivoCantidad Cantidad total que debe alcanzarse para completar el reto.
 * @property progresoActual Cantidad acumulada hasta el momento.
 * @property fechaInicio Marca de tiempo (en milisegundos) en la que comienza el reto.
 * @property fechaFin Marca de tiempo (en milisegundos) límite para cumplir el reto.
 * @property completado Indica si el reto ya se ha alcanzado.
 */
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
    /**
     * Valores admitidos para [tipoMeta] con el fin de evitar literales duplicados.
     */
    companion object {
        const val TIPO_LIBROS = "LIBROS"
        const val TIPO_PAGINAS = "PAGINA"
    }
}