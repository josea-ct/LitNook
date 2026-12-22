package com.litnook.ui.pantallas

import androidx.lifecycle.ViewModel
import com.litnook.data.LitNookGestor
import com.litnook.domain.Mascota
import com.litnook.domain.Reto
import com.litnook.domain.SesionLectura
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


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

class HabitosViewModel (
    gestor: LitNookGestor
): ViewModel() {
    /** Estado interno mutable, modificable únicamente desde dentro del ViewModel */
    private val _uiState = MutableStateFlow(HabitosUiState())
    /** Estado público de solo lectura que observa la pantalla. */
    val uiState: StateFlow<HabitosUiState> = _uiState.asStateFlow()


}