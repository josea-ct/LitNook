package com.litnook.data

import com.litnook.BuildConfig
import com.litnook.data.local.EstanteriaDao
import com.litnook.data.local.LibroDao
import com.litnook.data.local.MascotaDao
import com.litnook.data.local.RetoDao
import com.litnook.data.local.SesionLecturaDao
import com.litnook.data.remote.RetrofitClient
import com.litnook.data.remote.toLibro
import com.litnook.domain.Estanteria
import com.litnook.domain.EstanteriaConLibros
import com.litnook.domain.Libro
import com.litnook.domain.LibroEstanteria
import com.litnook.domain.Mascota
import com.litnook.domain.Reto
import com.litnook.domain.SesionLectura
import kotlinx.coroutines.flow.Flow
import retrofit2.Retrofit

/**
 * Fachada / gestor central de datos de **LitNook** (capa `data`).
 *
 * Coordina el acceso a la persistencia local mediante Room (a través de los DAOs)
 * y las consultas remotas a la API de Google Books mediante [RetrofitClient],
 * exponiendo flujos reactivos ([Flow]) y operaciones suspendidas para los ViewModels.
 *
 * @property libroDao DAO para operaciones sobre [Libro].
 * @property estanteriaDao DAO para [Estanteria], tabla puente [LibroEstanteria] y relaciones [EstanteriaConLibros].
 * @property sesionLecturaDao DAO para el historial y métricas de [SesionLectura].
 * @property mascotaDao DAO para el estado de Nook ([Mascota]).
 * @property retoDao DAO para la gestión de [Reto].
 */
class LitNookGestor (
    private val libroDao: LibroDao,
    private val estanteriaDao: EstanteriaDao,
    private val sesionLecturaDao: SesionLecturaDao,
    private val mascotaDao: MascotaDao,
    private val retoDao: RetoDao
) {
    // Libros
    /**
     * Inserta o reemplaza un libro en la biblioteca local.
     *
     * @param libro Entidad [Libro] a guardar.
     * @return Identificador (`Long`).
     */
    suspend fun insertarLibro(libro: Libro) = libroDao.insertarLibros(libro)
    /**
     * Actualiza los datos de un libro existente.
     *
     * @param libro Entidad [Libro] con los cambios a persistir.
     */
    suspend fun actualizarLibro(libro: Libro) = libroDao.actualizarLibro(libro)
    /**
     * Elimina un libro de la base de datos local.
     *
     * @param libro Entidad [Libro] a borrar.
     */
    suspend fun eliminarlLibro(libro:Libro) = libroDao.eliminarLibro(libro)

    /**
     * Obtiene todos los libros ordenados por fecha de alta descendente.
     *
     * @return [Flow] reactivo con la lista de [Libro].
     */
    fun obtenerTodosLosLibros(): Flow<List<Libro>> = libroDao.obtenerTodoLosLibros()

    /**
     * Filtra los libros según su estado de lectura.
     *
     * @param estado Estado de lectura (por ejemplo, constantes de [Libro.Companion]).
     * @return [Flow] reactivo con los libros coincidentes.
     */
    fun obtenerLibrosPorEstado(estado: String): Flow<List<Libro>> =
        libroDao.obtenerLibrosPorEstado(estado)

    /**
     * Observa un libro concreto por su identificador.
     *
     * @param idLibro Identificador único del libro.
     * @return [Flow] con el [Libro] o `null` si no existe.
     */
    fun obtenerLibroPorId(idLibro: Int): Flow<Libro?> = libroDao.obtenerLibroPorId(idLibro)

    /**
     * Busca un libro local a partir de su identificador en Google Books.
     *
     * @param googleBookId Identificador remoto del volumen.
     * @return El [Libro] guardado si existe, o `null` en caso contrario.
     */
    suspend fun buscarPorGoogleBookId(googleBookId: String): Libro? =
        libroDao.buscarPorGoogleBookId(googleBookId)

    // Estanterías
    /**
     * Inserta o reemplaza una estantería personalizada.
     *
     * @param estanteria Entidad [Estanteria] a guardar.
     * @return Identificador (`Long`) asignado en Room.
     */
    suspend fun insertarEstanteria(estanteria: Estanteria) =
        estanteriaDao.insertarEstanteria(estanteria)

    /**
     * Actualiza una estantería existente.
     *
     * @param estanteria Entidad [Estanteria] modificada.
     */
    suspend fun actualizarEstanteria(estanteria: Estanteria) =
        estanteriaDao.actualizarEstanteria(estanteria)

    /**
     * Elimina una estantería de la base de datos.
     *
     * @param estanteria Entidad [Estanteria] a borrar.
     */
    suspend fun eliminarEstanteria(estanteria: Estanteria) =
        estanteriaDao.eliminarEstanteria(estanteria)

    /**
     * Vincula un libro a una estantería creando el registro correspondiente en [LibroEstanteria].
     *
     * @param idLibro Identificador del libro.
     * @param idEstanteria Identificador de la estantería.
     */
    suspend fun vincularLibroEstanteria(idLibro: Int, idEstanteria: Int) {
        val relacion = LibroEstanteria(idLibro = idLibro, idEstanteria = idEstanteria)
        estanteriaDao.insertarLibroEnEstanteria(relacion)
    }

    /**
     * Elimina el vínculo entre un libro y una estantería.
     *
     * @param idLibro Identificador del libro.
     * @param idEstanteria Identificador de la estantería.
     */
    suspend fun desvincularLibroEstanteria(idLibro: Int, idEstanteria: Int) {
        val relacion = LibroEstanteria(idLibro = idLibro, idEstanteria = idEstanteria)
        estanteriaDao.eliminarLibroDeEstanteria(relacion)
    }

    /**
     * Obtiene todas las estanterías ordenadas alfabéticamente.
     *
     * @return [Flow] reactivo con la lista de [Estanteria].
     */
    fun obtenerTodasLasEstanterias(): Flow<List<Estanteria>> =
        estanteriaDao.obtenerTodasLasEstanterias()

    /**
     * Obtiene todas las estanterías junto con sus libros asociados.
     *
     * @return [Flow] reactivo con la lista de [EstanteriaConLibros].
     */
    fun obtenerEstanteriasConLibros(): Flow<List<EstanteriaConLibros>> =
        estanteriaDao.obtenerEstanteriasConLibros()

    /**
     * Obtiene una estantería concreta junto con los libros que contiene.
     *
     * @param idEstanteria Identificador de la estantería.
     * @return [Flow] reactivo con la proyección [EstanteriaConLibros].
     */
    fun obtenerEstanteriaConLibrosPorId(idEstanteria: Int): Flow<EstanteriaConLibros> =
        estanteriaDao.obtenerEstanteriaConLibrosPorId(idEstanteria)

    /**
     * Obtiene los identificadores de las estanterías a las que pertenece un libro.
     *
     * @param idLibro Identificador del libro.
     * @return [Flow] con la lista de `idEstanteria`.
     */
    fun obtenerIdsEstanteriasDeLibro(idLibro: Int): Flow<List<Int>> =
        estanteriaDao.obtenerIdsEstanteriasDeLibro(idLibro)

    // Sesion de lectura

    /**
     * Registra una nueva sesión de lectura o reemplaza una existente.
     *
     * @param sesionLectura Sesión a persistir.
     * @return Identificador (`Long`) asignado en Room.
     */
    suspend fun insertarSesionLectura(sesionLectura: SesionLectura): Long =
        sesionLecturaDao.insertarSesionLectura(sesionLectura)

    /**
     * Actualiza una sesión de lectura existente.
     *
     * @param sesionLectura Sesión con los datos modificados.
     */
    suspend fun actualizarSesionLectura(sesionLectura: SesionLectura) =
        sesionLecturaDao.actualizarSesionLectura(sesionLectura)

    /**
     * Elimina una sesión de lectura.
     *
     * @param sesionLectura Sesión a borrar.
     */
    suspend fun eliminarSesionLectura(sesionLectura: SesionLectura) =
        sesionLecturaDao.eliminarSesionLectura(sesionLectura)

    /**
     * Obtiene todo el historial de sesiones de lectura.
     *
     * @return [Flow] reactivo con las [SesionLectura].
     */
    fun obtenerTodasLasSesiones(): Flow<List<SesionLectura>> =
        sesionLecturaDao.obtenerTodasLasSesiones()

    /**
     * Obtiene las sesiones registradas para un libro concreto.
     *
     * @param idLibro Identificador del libro.
     * @return [Flow] reactivo con las sesiones del libro.
     */
    fun obtenerSesionesPorLibro(idLibro: Int): Flow<List<SesionLectura>> =
        sesionLecturaDao.obtenerSesionesPorLibro(idLibro)

    /**
     * Obtiene las sesiones comprendidas entre dos marcas de tiempo (en milisegundos).
     *
     * @param inicio Fecha/hora inicial (inclusive).
     * @param fin Fecha/hora final (inclusive).
     * @return [Flow] reactivo con las sesiones del intervalo.
     */
    fun obtenerSesionesEnRango(inicio: Long, fin: Long): Flow<List<SesionLectura>> =
        sesionLecturaDao.obtenerSesionesEnRango(inicio, fin)

    /**
     * Obtiene el total acumulado de minutos leídos.
     *
     * @return [Flow] con el total o `null` si no hay registros.
     */
    fun obtenerTotalMinutosLeidos(): Flow<Int?> =
        sesionLecturaDao.obtenerTotalMinutosLeidos()

    /**
     * Obtiene el total de páginas avanzadas desde una fecha dada (en milisegundos).
     *
     * @param desdeFecha Marca de tiempo de corte.
     * @return [Flow] con la suma de páginas o `null` si no hay registros.
     */
    fun obtenerPaginasDesde(desdeFecha: Long): Flow<Int?> =
        sesionLecturaDao.obtenerPaginasDesde(desdeFecha)

    // Mascota

    /**
     * Guarda o actualiza el estado completo de la mascota Nook.
     *
     * @param mascota Entidad [Mascota] a persistir.
     */
    suspend fun guardarOActualizarMascota(mascota: Mascota) =
        mascotaDao.guardarOActualizarMascota(mascota)

    /**
     * Observa en tiempo real el estado de la mascota.
     *
     * @return [Flow] reactivo con [Mascota].
     */
    fun obtenerMascota(): Flow<Mascota> = mascotaDao.obtenerMascota()

    /**
     * Recupera una única lectura del estado actual de la mascota.
     *
     * @return La [Mascota] actual o `null` si aún no existe.
     */
    suspend fun obtenerMascotaUnaVez(): Mascota? =
        mascotaDao.obtenerMascotaUnaVez()

    /**
     * Actualiza el estado de ánimo de la mascota.
     *
     * @param estadoAnimo Nuevo estado de ánimo (por ejemplo, constantes de [Mascota.Companion]).
     */
    suspend fun actualizarEstadoAnimo(estadoAnimo: String) =
        mascotaDao.actualizarEstadoAnimo(estadoAnimo)

    // Retos

    /**
     * Inserta o reemplaza un reto de lectura.
     *
     * @param reto Entidad [Reto] a guardar.
     * @return Identificador (`Long`) asignado en Room.
     */
    suspend fun insertarReto(reto: Reto): Long = retoDao.insertarReto(reto)

    /**
     * Actualiza un reto existente.
     *
     * @param reto Entidad [Reto] modificada.
     */
    suspend fun actualizarReto(reto: Reto) = retoDao.actualizarReto(reto)

    /**
     * Elimina un reto de lectura.
     *
     * @param reto Entidad [Reto] a borrar.
     */
    suspend fun eliminarReto(reto: Reto) = retoDao.eliminarReto(reto)

    /**
     * Obtiene todos los retos registrados.
     *
     * @return [Flow] reactivo con la lista de [Reto].
     */
    fun obtenerTodosLosRetos(): Flow<List<Reto>> = retoDao.obtenerTodosLosRetos()

    /**
     * Obtiene los retos aún activos (no completados).
     *
     * @return [Flow] reactivo con los [Reto] activos.
     */
    fun obtenerRetosActivos(): Flow<List<Reto>> = retoDao.obtenerRetosActivos()

    /**
     * Obtiene los retos ya completados.
     *
     * @return [Flow] reactivo con los [Reto] completados.
     */
    fun obtenerRetosCompletados(): Flow<List<Reto>> = retoDao.obtenerRetosCompletados()

    /**
     * Actualiza el progreso y el estado de completado de un reto.
     *
     * @param idReto Identificador del reto.
     * @param nuevoProgreso Nueva cantidad acumulada.
     * @param completado Indica si se ha alcanzado el objetivo.
     */
    suspend fun actualizarProgresoReto(idReto: Int, nuevoProgreso: Int, completado: Boolean) =
        retoDao.actualizarProgresoReto(idReto, nuevoProgreso, completado)

    // Google Books API

    /**
     * Busca libros en la API de Google Books a partir de una consulta textual.
     *
     * @param consulta Texto de búsqueda (título, autor o término libre).
     * @return Lista de [Libro] mapeados desde la respuesta remota, o vacía si no hay resultados.
     */
    suspend fun buscarLibrosEnApi(consulta: String): List<Libro> {
        val respuesta = RetrofitClient.api.buscarLibros(
            consulta = consulta,
            apiKey = BuildConfig.GOOGLE_BOOKS_API_KEY
        )
        return respuesta.items?.map { it.toLibro() } ?: emptyList()
    }

    /**
     * Busca un libro concreto en Google Books por su código ISBN.
     *
     * @param isbn Código ISBN (10 o 13).
     * @return El primer [Libro] mapeado si existe coincidencia, o `null` en caso contrario.
     */
    suspend fun buscarPorIsbnEnApi(isbn: String): Libro? {
        val respuesta = RetrofitClient.api.buscarLibros(
            consulta = "isbn:$isbn",
            maxResults = 1,
            apiKey = BuildConfig.GOOGLE_BOOKS_API_KEY
        )

        return respuesta.items?.firstOrNull()?.toLibro()
    }
}