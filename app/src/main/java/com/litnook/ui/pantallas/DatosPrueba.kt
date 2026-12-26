package com.litnook.ui.pantallas

import android.graphics.drawable.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.ui.graphics.vector.ImageVector

/**
* Modelo de datos temporal para representar un libro en las vistas previas y prototipos de UI.
*
* Se sustituirá por la entidad definitiva de Room y los DTOs de la API de Google Books
* en los siguientes sprints.
*
* @property id Identificador único del libro dentro de la lista de prueba.
* @property titulo Título del libro.
* @property autor Nombre del autor o autores.
* @property portadaUrl URL de la imagen de portada (vacía por defecto para probar el marcador de respaldo).
* @property paginasTotales Número total de páginas del libro.
* @property paginasLeidas Número de páginas leídas hasta el momento.
* @property estadoLectura Estado actual de lectura (ej. `"Leyendo"`, `"Por leer"`, `"Leídos"`, `"Quiero leer"`).
*/
data class LibroPrueba(
    val id: Int,
    val titulo: String,
    val autor: String,
    val portadaUrl: String = "",
    val paginasTotales: Int,
    val paginasLeidas: Int,
    val estadoLectura: String // "Leyendo", "Por leer", "Leídos", "Quiero leer"
)

data class EstanteriaPrueba(
    val id: Int,
    val nombre: String,
    val cantidadLibros: Int,
    val icono : ImageVector = Icons.Rounded.AutoAwesome
)

object DatosPrueba {
    val listaEstanterias = listOf(
        EstanteriaPrueba(1, "Favoritos", 4, Icons.Rounded.Favorite),
        EstanteriaPrueba(2, "Fantasía", 7, Icons.Rounded.AutoAwesome),
        EstanteriaPrueba(3, "Pendientes", 3, Icons.Rounded.Schedule)
    )

    val listaLibros = listOf(
        LibroPrueba(
            id = 1,
            titulo = "El nombre del viento",
            autor = "Patrick Rothfuss",
            paginasTotales = 872,
            paginasLeidas = 340,
            estadoLectura = "Leyendo"
        ),
        LibroPrueba(
            id = 2,
            titulo = "La sombra del viento",
            autor = "Carlos Ruiz Zafón",
            paginasTotales = 576,
            paginasLeidas = 576,
            estadoLectura = "Leídos"
        ),
        LibroPrueba(
            id = 3,
            titulo = "Dune",
            autor = "Frank Herbert",
            paginasTotales = 704,
            paginasLeidas = 0,
            estadoLectura = "Por leer"
        ),
        LibroPrueba(
            id = 4,
            titulo = "Proyecto Hail Mary",
            autor = "Andy Weir",
            paginasTotales = 544,
            paginasLeidas = 0,
            estadoLectura = "Quiero leer"
        )
    )
}