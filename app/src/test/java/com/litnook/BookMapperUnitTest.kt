package com.litnook

import com.litnook.data.remote.ImageLinksDto
import com.litnook.data.remote.IndustryIdentifierDto
import com.litnook.data.remote.VolumeDto
import com.litnook.data.remote.VolumeInfoDto
import com.litnook.data.remote.toLibro
import org.junit.Test

import org.junit.Assert.*

/**
 * Pruebas unitarias para la función de extensión `VolumeDto.toLibro()`.
 *
 * Verifica la prioridad de identificadores ISBN, la normalización de portadas
 * y los valores por defecto cuando faltan metadatos de Google Books API.
 */

class BookMapperUnitTest {

    /** Comprueba que se prioriza ISBN_13 sobre ISBN_10 y se convierte `http://` a `https://`. */
    @Test
    fun toLibro_priorizaIsbn13YNormalizaPortadaAHttps() {
        val dto = VolumeDto(
            id = "vol-1",
            volumeInfo = VolumeInfoDto(
                title = "Clean Code",
                authors = listOf("Robert C. Martin"),
                pageCount = 464,
                industryIdentifiers = listOf(
                    IndustryIdentifierDto(type = "ISBN_10", identifier = "0132350882"),
                    IndustryIdentifierDto(type = "ISBN_13", identifier = "9780132350884")
                ),
                imageLinks = ImageLinksDto(
                    thumbnail = "http://books.google.com/portada.jpg",
                    smallThumbnail = null
                )
            )
        )

        val libro = dto.toLibro()

        assertEquals("vol-1", libro.googleBookId)
        assertEquals("9780132350884", libro.isbn)
        assertEquals("https://books.google.com/portada.jpg", libro.portadaUrl)
        assertEquals("POR_LEER", libro.estadoLectura)
        assertEquals(0, libro.paginasLeidas)
    }

    /** Verifica los valores por defecto cuando el DTO no contiene información de volumen. */
    @Test
    fun toLibro_dtoVacio() {
        val dto = VolumeDto(id = "")

        val libro = dto.toLibro()

        assertEquals("", libro.googleBookId)
        assertEquals("", libro.isbn)
        assertEquals("Sin titulo", libro.titulo)
        assertEquals("Autor desconocido", libro.autor)
        assertNull(libro.portadaUrl)
        assertEquals(0, libro.paginasTotales)
        assertEquals(0, libro.paginasLeidas)
        assertEquals("POR_LEER", libro.estadoLectura)
    }

    /** Comprueba que múltiples autores se concatenan separados por coma. */
    @Test
    fun toLibro_variosAutores() {
        val dto = VolumeDto(
            id = "vol-1",
            volumeInfo = VolumeInfoDto(
                title = "Clean Code",
                authors = listOf("Robert C. Martin", "Felipe Martínez"),
                pageCount = 464,
                industryIdentifiers = listOf(
                    IndustryIdentifierDto(type = "ISBN_10", identifier = "0132350882"),
                    IndustryIdentifierDto(type = "ISBN_13", identifier = "9780132350884")
                ),
                imageLinks = ImageLinksDto(
                    thumbnail = "http://books.google.com/portada.jpg",
                    smallThumbnail = null
                )
            )
        )

        val libro = dto.toLibro()
        assertEquals("Robert C. Martin, Felipe Martínez", libro.autor)
    }

    /** Comprueba que una lista vacía de identificadores deja el ISBN vacío. */
    @Test
    fun toLibro_isbnNoValido() {
        val dto = VolumeDto(
            id = "vol-1",
            volumeInfo = VolumeInfoDto(
                title = "Clean Code",
                authors = listOf("Robert C. Martin"),
                pageCount = 464,
                industryIdentifiers = emptyList(),
                imageLinks = ImageLinksDto(
                    thumbnail = "http://books.google.com/portada.jpg",
                    smallThumbnail = null
                )
            )
        )

        val libro = dto.toLibro()

        assertEquals("", libro.isbn)
    }

    /** Comprueba que `pageCount = null` se mapea a `0` páginas totales. */
    @Test
    fun toLibro_paginasNulas() {
        val dto = VolumeDto(
            id = "vol-1",
            volumeInfo = VolumeInfoDto(
                title = "Clean Code",
                authors = listOf("Robert C. Martin"),
                pageCount = null,
                industryIdentifiers = listOf(
                    IndustryIdentifierDto(type = "ISBN_10", identifier = "0132350882"),
                    IndustryIdentifierDto(type = "ISBN_13", identifier = "9780132350884")
                ),
                imageLinks = ImageLinksDto(
                    thumbnail = "http://books.google.com/portada.jpg",
                    smallThumbnail = null
                )
            )
        )

        val libro = dto.toLibro()

        assertEquals(0, libro.paginasTotales)
    }
}