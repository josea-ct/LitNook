package com.litnook.ui.pantallas

// Modelos temporales para la UI (luego se sustituyen)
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
    val cantidadLibros: Int
)

object DatosPrueba {
    val listaEstanterias = listOf(
        EstanteriaPrueba(1, "Favoritos", 4),
        EstanteriaPrueba(2, "Fantasía", 7),
        EstanteriaPrueba(3, "Pendientes", 3)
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