package com.litnook.data.remote

import com.google.gson.annotations.SerializedName

/**
 * Respuesta raíz devuelta por el endpoint `volumes` de la API de Google Books.
 *
 * @property items Lista de volúmenes coincidentes con la consulta, o `null` si no hay resultados.
 */
data class BookResponseDto (
    @SerializedName("items")
    val items: List<VolumeDto>? = null
)

/**
 * Representa un volumen individual dentro de la respuesta de Google Books API.
 *
 * @property id Identificador único del volumen en Google Books.
 * @property volumeInfo Metadatos bibliográficos y multimedia del libro.
 */
data class VolumeDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("volumeInfo")
    val volumeInfo: VolumeInfoDto? = null
)

/**
 * Bloque `volumeInfo` con los datos descriptivos de un libro en Google Books API.
 *
 * @property title Título del libro.
 * @property authors Lista de autores devueltos por el servicio.
 * @property pageCount Número total de páginas reportado por la API.
 * @property industryIdentifiers Identificadores normalizados (por ejemplo, `ISBN_13` o `ISBN_10`).
 * @property imageLinks Enlaces a imágenes de portada disponibles para el volumen.
 */
data class VolumeInfoDto(
    @SerializedName("title")
    val title: String? = null,
    @SerializedName("authors")
    val authors: List<String>? = null,
    @SerializedName("pageCount")
    val pageCount: Int? = null,
    @SerializedName("industryIdentifiers")
    val industryIdentifiers: List<IndustryIdentifierDto>? = null,
    @SerializedName("imageLinks")
    val imageLinks: ImageLinksDto? = null
)

/**
 * Identificador bibliográfico individual dentro de `industryIdentifiers`.
 *
 * @property type Tipo de identificador (por ejemplo, `"ISBN_13"` o `"ISBN_10"`).
 * @property identifier Valor del código ISBN o identificador asociado.
 */
data class IndustryIdentifierDto(
    @SerializedName("type")
    val type: String? = null,
    @SerializedName("identifier")
    val identifier: String? = null
)
/**
 * URLs de miniaturas asociadas a la portada de un volumen en Google Books API.
 *
 * @property thumbnail URL de portada de tamaño estándar (suele requerir normalización a HTTPS).
 * @property smallThumbnail URL de portada en miniatura como respaldo.
 */
data class ImageLinksDto(
    @SerializedName("thumbnail")
    val thumbnail: String? = null,
    @SerializedName("smallThumbnail")
    val smallThumbnail: String? = null
)