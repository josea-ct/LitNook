package com.litnook.ui.navigation

import android.media.Image
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalLibrary
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocalLibrary
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.vector.ImageVector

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
sealed class RutaPrincipal(
    val ruta: String,
    val titulo: String,
    val iconoSeleccionado: ImageVector,
    val iconoSinSeleccionar: ImageVector
) {
    // Pantalla de Inicio (Refugio personal, racha diaria y macota Nook)
    data object Inicio: RutaPrincipal(
        ruta = "inicio",
        titulo = "Inicio",
        iconoSeleccionado = Icons.Filled.Home,
        iconoSinSeleccionar = Icons.Outlined.Home
    )
    //Pantalla de Biblioteca (Colección de libros y estanterías)
    data object Biblioteca : RutaPrincipal(
        ruta = "biblioteca",
        titulo = "Biblioteca",
        iconoSeleccionado = Icons.Filled.LocalLibrary,
        iconoSinSeleccionar = Icons.Outlined.LocalLibrary
    )
    //Pantalla de Búsqueda(Consulta a Google Books API, alta manual)
    data object Buscar : RutaPrincipal(
        ruta = "buscar",
        titulo = "Buscar",
        iconoSeleccionado = Icons.Filled.Search,
        iconoSinSeleccionar = Icons.Outlined.Search
    )
    //Pantalla de Hábitos (Estadísticas de lectura y retos mensuales/anuales)
    data object Habitos : RutaPrincipal(
        ruta = "habitos",
        titulo = "Hábitos",
        iconoSeleccionado = Icons.Filled.BarChart,
        iconoSinSeleccionar = Icons.Outlined.BarChart
    )
    //Pantalla de Perfil (Ajustes, modo oscuro y recordatorios)
    data object Perfil : RutaPrincipal(
        ruta = "perfil",
        titulo = "Perfil",
        iconoSeleccionado = Icons.Filled.Person,
        iconoSinSeleccionar = Icons.Outlined.Person
    )
    //Bloque estático para acceder a la lista
    companion object{
        val listaPestanas = listOf(Inicio, Biblioteca, Buscar, Habitos, Perfil)
    }

}

