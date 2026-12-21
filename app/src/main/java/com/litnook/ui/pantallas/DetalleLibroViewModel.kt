package com.litnook.ui.pantallas

import com.litnook.domain.Estanteria
import com.litnook.domain.Libro
import com.litnook.domain.SesionLectura
/**
 * Representa el estado inmutable de la interfaz para la pantalla de Detalle de un Libro.
 *
 * @property libro Libro que se está visualizando actualmente, o null mientras carga.
 * @property todasLasEstanterias Lista de todas las estanterías creadas por el usuario.
 * @property idsEstanteriasDelLibro IDs de las estanterías a las que pertenece este libro.
 * @property sesionesHistorial Historial de sesiones de lectura registradas para este libro.
 * @property cargando Indica si se están recuperando los datos iniciales del libro.
 * @property error Mensaje de error si falla alguna operación, o null si no hay errores.
 */
data class DetalleLibroUiState(
    val libro: Libro? = null,
    val todasLasEstanterias: List<Estanteria> = emptyList(),
    val idsEstanteriasDelLibro: Set<Int> = emptySet(),
    val sesionesHistorial: List<SesionLectura> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null
    )

class DetalleLibroViewModel {
}