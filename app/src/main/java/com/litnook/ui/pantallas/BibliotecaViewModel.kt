package com.litnook.ui.pantallas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.litnook.data.LitNookGestor
import com.litnook.domain.Estanteria
import com.litnook.domain.EstanteriaConLibros
import com.litnook.domain.Libro
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


/**
 * Representa el estado inmutable de la interfaz para la pantalla de Biblioteca y el buscador.
 *
 * @property libros Lista completa de libros guardados en local.
 * @property estanterias Lista de estanterías personalizadas junto con sus libros asociados.
 * @property filtroEstado Filtro de lectura activo ("TODOS", "LEYENDO", "POR_LEER", "LEIDO").
 * @property textoBusqueda Texto introducido actualmente por el usuario en la barra de búsqueda.
 * @property resultadosApi Lista de libros obtenidos tras consultar la API de Google Books.
 * @property cargando Indica si hay una petición de red en curso.
 * @property error Mensaje de error para mostrar al usuario si falla una operación, o null si no hay errores.
 */
data class BibliotecaUiState (
    val libros: List<Libro> = emptyList(),
    val estanterias: List<EstanteriaConLibros> = emptyList(),
    val filtroEstado: String = "TODOS",
    val textoBusqueda: String = "",
    val resultadosApi: List<Libro> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null
)

/**
 * ViewModel encargado de gestionar la lógica de presentación y el estado de la Biblioteca.
 *
 * Actúa como intermediario entre la interfaz de Jetpack Compose y el repositorio central
 * [LitNookGestor], exponiendo los datos de forma reactiva mediante [StateFlow].
 *
 * @param gestor Repositorio único de acceso a datos locales (Room) y remotos (Google Books API).
 */
class BibliotecaViewModel (
    private val gestor: LitNookGestor
): ViewModel() {
    /** Estado interno mutable, modificable únicamente desde dentro del ViewModel. */
    private val _uiState = MutableStateFlow(BibliotecaUiState())
    /** Estado público de solo lectura que observa la interfaz de Jetpack Compose. */
    val uiState: StateFlow<BibliotecaUiState> = _uiState.asStateFlow()

    init {
        cargarBibliotecaLocal()
        cargarEstanterias()
    }

    /**
     * Observa de forma continua la lista de libros en la base de datos y actualiza el estado de la UI
     * cada vez que se produce un cambio en la base de datos.
     */
    private fun cargarBibliotecaLocal() {
        viewModelScope.launch {
            gestor.obtenerTodosLosLibros().collect { listaLibros -> _uiState.update { it.copy(libros = listaLibros) }
            }
        }
    }
    /**
     * Observa de forma continua las estanterías personalizadas junto con sus libros relacionados
     * y mantiene actualizado [BibliotecaUiState.estanterias].
     */
    private fun cargarEstanterias() {
        viewModelScope.launch {
            gestor.obtenerEstanteriasConLibros().collect { listaEstanterias -> _uiState.update { it.copy(estanterias = listaEstanterias) } }
        }
    }

    /**
     * Cambia el filtro de estado de lectura seleccionado en la interfaz.
     *
     * @param nuevoEstado Nuevo estado a filtrar (ej. "TODOS", "LEYENDO", "POR_LEER", "LEIDO").
     */
    fun cambiarFiltroEstado(nuevoEstado: String) {
        _uiState.update { it.copy(filtroEstado = nuevoEstado) }
    }
    /**
     * Actualiza el texto de búsqueda escrito por el usuario en el buscador.
     *
     * @param texto Cadena de texto actual del campo de búsqueda.
     */
    fun actualizarTextoBusqueda(texto: String) {
        _uiState.update { it.copy(textoBusqueda = texto) }
    }
    /**
     * Realiza una búsqueda asíncrona en la API de Google Books.
     * No ejecuta ninguna petición si [consulta] está vacía o solo contiene espacios.
     *
     * @param consulta Título, autor o palabra clave del libro a buscar.
     */
    fun buscarEnGoogleBooks(consulta: String) {
        if (consulta.isBlank()) return
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            try {
                val resultados = gestor.buscarLibrosEnApi(consulta)
                _uiState.update { it.copy(resultadosApi = resultados, cargando = false) }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        cargando = false,
                        error = "No se pudo conectar con Google Books: ${e.message}"
                    )
                }
            }
        }
    }
    /**
     * Limpia los resultados de la última búsqueda en Google Books, vacía el texto
     * de búsqueda y descarta cualquier error activo.
     */
    fun limpiarResultadosApi() {
        _uiState.update { it.copy(resultadosApi = emptyList(), textoBusqueda = "", error = null) }
    }
    /**
     * Inserta un nuevo libro en la biblioteca local.
     *
     * @param libro Instancia de [Libro] que se desea guardar.
     */
    fun agregarLibro(libro: Libro) {
        viewModelScope.launch {
            gestor.insertarLibro(libro)
        }
    }
    /**
     * Elimina un libro existente de la biblioteca local).
     *
     * @param libro Instancia de [Libro] que se desea borrar.
     */
    fun eliminarLibro(libro: Libro) {
        viewModelScope.launch {
            gestor.eliminarlLibro(libro)
        }
    }
    /**
     * Crea y guarda una nueva estantería personalizada si el nombre no está en blanco.
     *
     * @param nombre Nombre visible de la estantería.
     * @param colorIcono Código o identificador del color asociado.
     */
    fun crearEstanteria(nombre: String, colorIcono: String) {
        if (nombre.isBlank()) return
        viewModelScope.launch {
            gestor.insertarEstanteria(
                Estanteria(nombre = nombre.trim(), colorIcono = colorIcono)
            )
        }
    }
    /**
     * Elimina una estantería personalizada de la base de datos local.
     *
     * @param estanteria Estantería que se desea eliminar.
     */
    fun eliminarEstanteria(estanteria: Estanteria) {
        viewModelScope.launch {
            gestor.eliminarEstanteria(estanteria)
        }
    }
    /**
     * Limpia el mensaje de error actual una vez que la interfaz lo ha mostrado.
     */
    fun limpiarError() {
        _uiState.update { it.copy(error = null) }
    }
}