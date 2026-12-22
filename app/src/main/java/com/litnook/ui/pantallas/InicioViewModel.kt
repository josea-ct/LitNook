package com.litnook.ui.pantallas

import com.litnook.domain.Libro
import com.litnook.domain.Mascota

/**
 * Representa el estado inmutable de la interfaz para la pantalla de Inicio.
 *
 * @property libroActual Primer libro en estado "LEYENDO" para destacar en la tarjeta principal, o null si no hay ninguno.
 * @property librosEnProgreso Lista de todos los libros que el usuario está leyendo actualmente.
 * @property mascota Estado actual de la mascota virtual Nook (nivel, experiencia, ánimo y racha).
 * @property totalLibrosLeidos Contador total de libros marcados como "LEIDO".
 * @property cargando Indica si se están cargando los datos iniciales.
 * @property error Mensaje de error en caso de fallo, o null si todo va bien.
 */
data class InicioUiState(
    val libroActual: Libro? = null,
    val librosEnProgreso: List<Libro> = emptyList(),
    val mascota: Mascota? = null,
    val totalLibrosLeidos: Int = 0,
    val cargando: Boolean = false,
    val error: String? = null
)

class InicioViewModel {
}