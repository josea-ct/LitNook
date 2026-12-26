package com.litnook.ui.pantallas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.litnook.data.LitNookGestor
import com.litnook.domain.Mascota
import com.litnook.domain.Reto
import com.litnook.domain.SesionLectura
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


/**
 * Representa el estado inmutable de la interfaz para la pantalla de Hábitos y Estadísticas.
 *
 * @property mascota Estado actual de la mascota virtual Nook (nivel, ánimo y racha de días).
 * @property retos Lista de retos de lectura activos o completados por el usuario.
 * @property sesiones Historial completo de sesiones de lectura registradas.
 * @property totalMinutosLeidos Suma total de minutos de lectura registrados.
 * @property totalPaginasLeidas Suma total de páginas avanzadas en las sesiones.
 * @property cargando Indica si se están cargando los datos iniciales.
 * @property error Mensaje de error en caso de fallo, o null si no hay errores.
 */
data class HabitosUiState(
    val mascota: Mascota? = null,
    val retos: List<Reto> = emptyList(),
    val sesiones: List<SesionLectura> = emptyList(),
    val totalMinutosLeidos: Int = 0,
    val totalPaginasLeidas: Int = 0,
    val cargando: Boolean = false,
    val error: String? = null
)

class HabitosViewModel(
    private val gestor: LitNookGestor
) : ViewModel() {
    /** Estado interno mutable, modificable únicamente desde dentro del ViewModel */
    private val _uiState = MutableStateFlow(HabitosUiState())

    /** Estado público de solo lectura que observa la pantalla. */
    val uiState: StateFlow<HabitosUiState> = _uiState.asStateFlow()


    init {
        cargarMascota()
    }

    /**
     * Observa el estado de la mascota.
     */
    private fun cargarMascota() {
        viewModelScope.launch {
            gestor.obtenerMascota().collect { mascota ->
                _uiState.update { it.copy(mascota = mascota) }
            }
        }
    }

    /**
     * Observa los retos almacenados locales.
     */
    private fun cargarRetos() {
        viewModelScope.launch {
            gestor.obtenerTodosLosRetos().collect { listaRetos ->
                _uiState.update { it.copy(retos = listaRetos) }
            }
        }
    }

    /**
     * Observa el historial de sesiones de lectura, calcula los minutos que se han pasado leyendo
     * totales y las páginas totales avanzadas.
     */
    private fun cargarSesiones() {
        viewModelScope.launch {

            _uiState.update { it.copy(cargando = true) }

            try {
                gestor.obtenerTodasLasSesiones().collect { listaSesiones ->
                    val minutosTotales = listaSesiones.sumOf { it.minutosLeidos }
                    val paginasTotales = listaSesiones.sumOf { it.paginasAvanzadas }

                    _uiState.update {
                        it.copy(
                            sesiones = listaSesiones,
                            totalMinutosLeidos = minutosTotales,
                            totalPaginasLeidas = paginasTotales,
                            cargando = false
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(cargando = false, error = "Error al cargar los hábitos: ${e.message}")
                }
            }
        }
    }

    /**
     * Guarda un nuevo reto de lectura en la base de datos.
     *
     * @param reto Instancia de [Reto] que se desea insertar.
     */
    fun agregarReto(reto: Reto) {
        viewModelScope.launch {
            gestor.insertarReto(reto)
        }
    }

    /**
     * Elimina un reto de la base de datos.
     *
     * @param reto Instancia de [Reto] que se desea eliminar.
     */
    fun eliminarReto(reto: Reto) {
        viewModelScope.launch {
            gestor.eliminarReto(reto)
        }
    }

    /**
     * Limpia el mensaje de error actual una vez mostrado por pantalla.
     */
    fun limpiarError() {
        _uiState.update { it.copy(error = null) }
    }
}