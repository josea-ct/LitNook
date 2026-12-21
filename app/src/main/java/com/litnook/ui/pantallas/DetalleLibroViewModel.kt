package com.litnook.ui.pantallas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.litnook.data.LitNookGestor
import com.litnook.domain.Estanteria
import com.litnook.domain.Libro
import com.litnook.domain.SesionLectura
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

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

class DetalleLibroViewModel(
    private val gestor: LitNookGestor
): ViewModel() {
    /** Estado interno mutable, modificable únicamente desde este ViewModel*/
    private val _uiState = MutableStateFlow(DetalleLibroUiState())
    /** Estado público de solo lectura que observa la pantalla.*/
    val uiState: StateFlow<DetalleLibroUiState> = _uiState.asStateFlow()

    /**
     * Carga la información de un libro, sus estanterías asociadas y su historial de lectura.
     *
     * @param idLibro Identificador único del libro.
     */
    fun cargarLibro(idLibro: Int) {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            try {
                gestor.obtenerLibroPorId(idLibro).collect { libroEncontrado ->
                    _uiState.update {
                        it.copy(libro = libroEncontrado, cargando = false)
                    }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(cargando = false, error = "Error al cargar el libro: ${e.message}")
                }
            }
        }

        viewModelScope.launch {
            gestor.obtenerEstanteriasConLibros().collect { listaEstanteriasConLibros ->
                val todas = listaEstanteriasConLibros.map { it.estanteria }
                val idsAsignados = listaEstanteriasConLibros
                    .filter { rel -> rel.libros.any { it.idLibro  == idLibro } }
                    .map { it.estanteria.idEstanteria }
                    .toSet()

                _uiState.update {
                    it.copy(
                        todasLasEstanterias = todas,
                        idsEstanteriasDelLibro = idsAsignados
                    )
                }
            }
        }

        // Observa el historial de sesiones de lectura de este libro
        viewModelScope.launch {
            gestor.obtenerSesionesPorLibro(idLibro).collect { sesiones ->
                _uiState.update {
                    it.copy(sesionesHistorial = sesiones)
                }
            }
        }
    }

    /**
     * Actualiza el número de páginas leídas y ajusta automáticamente el estado del libro:
     * - Si llega al total (y el total > 0), pasa a [Libro.ESTADO_LEIDO].
     * - Si es mayor que 0 y menor que el total, pasa a [Libro.ESTADO_LEYENDO].
     *
     * @param nuevasPaginas Número actual de páginas leídas.
     */
    fun actualizarPaginasLeidas(nuevasPaginas: Int) {
        val libroActual = _uiState.value.libro ?: return
        val paginasValidas = nuevasPaginas.coerceIn(0, maxOf(libroActual.paginasTotales))

        val nuevoEstado = when {
            libroActual.paginasTotales in 1..paginasValidas -> Libro.ESTADO_LEIDO
            paginasValidas > 0 -> Libro.ESTADO_LEYENDO
            else -> Libro.ESTADO_POR_LEER
        }

        val libroActualizado = libroActual.copy (
            paginasLeidas = paginasValidas,
            estadoLectura = nuevoEstado
        )

        viewModelScope.launch {
            gestor.actualizarLibro(libroActualizado)
        }
    }
    /**
     * Cambia manualmente el estado de lectura del libro ("POR_LEER", "LEYENDO", "LEIDO").
     * Si se marca como leído y tiene páginas totales definidas, completa el progreso.
     *
     * @param nuevoEstado Constante de estado definida en [Libro].
     */
    fun cambiarEstadoLectura(nuevoEstado: String) {
        val libroActual = _uiState.value.libro ?: return
        val paginasAjustadas = if (nuevoEstado == Libro.ESTADO_LEIDO && libroActual.paginasTotales > 0) {
            libroActual.paginasTotales
        } else {
            libroActual.paginasLeidas
        }

        viewModelScope.launch {
            gestor.actualizarLibro(
                libroActual.copy(
                    estadoLectura = nuevoEstado,
                    paginasLeidas = paginasAjustadas
                )
            )
        }
    }
}