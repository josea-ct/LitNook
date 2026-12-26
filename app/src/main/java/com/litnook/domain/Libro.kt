package com.litnook.domain

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Representa un libro persistido en la tabla `libros`.
 *
 * Almacena los metadatos bibliográficos (locales o procedentes de Google Books API),
 * el progreso de lectura, la valoración personal y el estado actual dentro de la biblioteca.
 *
 * @property idLibro Identificador único autogenerado de la entidad.
 * @property googleBookId Identificador del volumen en la API de Google Books, si procede de búsqueda remota.
 * @property isbn Código ISBN (10 o 13) asociado al libro.
 * @property titulo Título del libro.
 * @property autor Autor o autores del libro.
 * @property portadaUrl URL de la imagen de portada (preferiblemente HTTPS).
 * @property paginasTotales Número total de páginas del libro.
 * @property paginasLeidas Cantidad de páginas leídas hasta el momento.
 * @property estadoLectura Estado actual de lectura; se recomienda usar [ESTADO_POR_LEER], [ESTADO_LEYENDO] o [ESTADO_LEIDO].
 * @property valoracion Valoración personal asignada por el usuario.
 * @property fechaAgregado Marca de tiempo (en milisegundos) en la que se añadió el libro.
 */
@Entity (tableName = "libros")
data class Libro(
    @PrimaryKey(autoGenerate = true)
    val idLibro: Int = 0,
    val googleBookId: String? = null,
    val isbn: String = "",
    val titulo: String,
    val autor: String,
    val portadaUrl: String? = null,
    val paginasTotales: Int = 0,
    val paginasLeidas: Int = 0,
    val estadoLectura: String = ESTADO_POR_LEER,
    val valoracion: Float = 0f,
    val fechaAgregado: Long = System.currentTimeMillis()
) {
    /**
     * Estados posibles en los que se encuentra un libro. [estadoLectura]
     */
    companion object {
        const val ESTADO_POR_LEER = "POR_LEER"
        const val ESTADO_LEIDO = "LEIDO"
        const val ESTADO_LEYENDO = "LEYENDO"
    }
}