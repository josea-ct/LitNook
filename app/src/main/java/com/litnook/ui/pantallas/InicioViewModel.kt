package com.litnook.ui.pantallas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.litnook.data.LitNookGestor
import com.litnook.domain.Libro
import com.litnook.domain.Mascota
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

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

class InicioViewModel (
    private val gestor: LitNookGestor
): ViewModel() {

    /** Estado interno mutable, modificable únicamente desde dentro del ViewModel. */
    private val _uiState = MutableStateFlow(InicioUiState())
    /** Estado público de solo lectura que observa la interfaz de Jetpack Compose. */
    val uiState: StateFlow<InicioUiState> = _uiState.asStateFlow()

    init {
        cargarResumenLectura()
        cargarMascota()
    }

    /**
     * Recoge los libros que están en progreso [Libro.ESTADO_LEYENDO] y el recuento total de
     * libros [Libro.ESTADO_LEIDO]
     */
    private fun cargarResumenLectura() {
        viewModelScope.launch{
            _uiState.update { it.copy(cargando = true) }

            try {
                gestor.obtenerTodosLosLibros().collect { listaLibros ->
                    val leyendo = listaLibros.filter { it.estadoLectura == Libro.ESTADO_LEYENDO }
                    val leidos = listaLibros.count { it.estadoLectura == Libro.ESTADO_LEIDO }

                    _uiState.update {
                        it.copy(
                            libroActual = leyendo.firstOrNull(),
                            librosEnProgreso = leyendo,
                            totalLibrosLeidos = leidos,
                            cargando = false
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(cargando = false, error = "Error al cargar el inicio: ${e.message}")
                }
            }
        }
    }

    /**
     * Observa el estado de Nook
     */
    private fun cargarMascota() {
        viewModelScope.launch {
            gestor.obtenerMascota().collect { mascotaActual ->
                _uiState.update {
                    it.copy(mascota = mascotaActual)
                }
            }
        }
    }

    /**
     * Limpia el mensaje de error actual tras mostrarse en la interfaz.
     */
    fun limpiarError() {
        _uiState.update {
            it.copy(error = null)
        }
    }
}