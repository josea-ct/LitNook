package com.litnook.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Search
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.annotation.DrawableRes
import androidx.work.Data
import com.litnook.R

/**
 * Clase sellada que centraliza todas las pantallas principales
 * de la barra de navegación inferior de LitNook.
 *
 * Cada destino guarda:
 * @property ruta Identificador único de texto que usa el NavHost para saber qué pantalla abrir.
 * @property titulo Texto visible debajo del icono en la barra inferior.
 * @property iconoSeleccionado Icono relleno cuando la pestaña está activa.
 * @property iconoSinSeleccionar Icono fino (contorno) cuando la pestaña está inactiva.
 */

sealed class IconoPantalla{
    data class Drawable(@DrawableRes val id: Int) : IconoPantalla()
    data class Vector(val imageVector: ImageVector) : IconoPantalla()
}


sealed class RutaPrincipal(
    val ruta: String,
    val titulo: String,
    val iconoSeleccionado: IconoPantalla,
    val iconoSinSeleccionar: IconoPantalla
) {
    // Pantalla de Inicio (Refugio personal, racha diaria y macota Nook)
    data object Inicio: RutaPrincipal(
        ruta = "inicio",
        titulo = "Inicio",
        iconoSeleccionado = IconoPantalla.Drawable(R.drawable.onigiri_fill),
        iconoSinSeleccionar = IconoPantalla.Drawable(R.drawable.onigiri),
    )
    //Pantalla de Biblioteca (Colección de libros y estanterías)
    data object Biblioteca : RutaPrincipal(
        ruta = "biblioteca",
        titulo = "Biblioteca",
        iconoSeleccionado = IconoPantalla.Drawable(R.drawable.books_fill),
        iconoSinSeleccionar = IconoPantalla.Drawable(R.drawable.books),
    )
    //Pantalla de Búsqueda(Consulta a Google Books API, alta manual)
    data object Buscar : RutaPrincipal(
        ruta = "buscar",
        titulo = "Buscar",
        iconoSeleccionado = IconoPantalla.Vector(Icons.Rounded.Search),
        iconoSinSeleccionar = IconoPantalla.Vector(Icons.Outlined.Search)
    )
    //Pantalla de Hábitos (Estadísticas de lectura y retos mensuales/anuales)
    data object Habitos : RutaPrincipal(
        ruta = "habitos",
        titulo = "Hábitos",
        iconoSeleccionado = IconoPantalla.Drawable(R.drawable.avocado_fill),
        iconoSinSeleccionar = IconoPantalla.Drawable(R.drawable.avocado),
    )
    //Pantalla de Perfil (Ajustes, modo oscuro y recordatorios)
    data object Perfil : RutaPrincipal(
        ruta = "perfil",
        titulo = "Perfil",
        iconoSeleccionado = IconoPantalla.Drawable(R.drawable.finn_the_human_fill),
        iconoSinSeleccionar = IconoPantalla.Drawable(R.drawable.finn_the_human),
    )
    //Bloque estático para acceder a la lista
    companion object{
        val listaPestanas = listOf(Inicio, Biblioteca, Buscar, Habitos, Perfil)
    }

}

