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

class LitNookGestor (
    private val libroDao: LibroDao,
    private val estanteriaDao: EstanteriaDao,
    private val sesionLecturaDao: SesionLecturaDao,
    private val mascotaDao: MascotaDao,
    private val retoDao: RetoDao
) {
    // Libros
    suspend fun insertarLibro(libro: Libro) = libroDao.insertarLibros(libro)
    suspend fun actualizarLibro(libro: Libro) = libroDao.actualizarLibro(libro)
    suspend fun eliminarlLibro(libro:Libro) = libroDao.eliminarLibro(libro)

    fun obtenerTodosLosLibros(): Flow<List<Libro>> = libroDao.obtenerTodoLosLibros()
    fun obtenerLibrosPorEstado(estado: String): Flow<List<Libro>> =
        libroDao.obtenerLibrosPorEstado(estado)
    fun obtenerLibroPorId(idLibro: Int): Flow<Libro?> = libroDao.obtenerLibroPorId(idLibro)
    suspend fun buscarPorGoogleBookId(googleBookId: String): Libro? =
        libroDao.buscarPorGoogleBookId(googleBookId)

    // Estanterías
    suspend fun insertarEstanteria(estanteria: Estanteria) =
        estanteriaDao.insertarEstanteria(estanteria)
    suspend fun actualizarEstanteria(estanteria: Estanteria) =
        estanteriaDao.actualizarEstanteria(estanteria)
    suspend fun eliminarEstanteria(estanteria: Estanteria) =
        estanteriaDao.eliminarEstanteria(estanteria)

    suspend fun vincularLibroEstanteria(idLibro: Int, idEstanteria: Int) {
        val relacion = LibroEstanteria(idLibro = idLibro, idEstanteria = idEstanteria)
        estanteriaDao.insertarLibroEnEstanteria(relacion)
    }

    suspend fun desvincularLibroEstanteria(idLibro: Int, idEstanteria: Int) {
        val relacion = LibroEstanteria(idLibro = idLibro, idEstanteria = idEstanteria)
        estanteriaDao.eliminarLibroDeEstanteria(relacion)
    }

    fun obtenerTodasLasEstanterias(): Flow<List<Estanteria>> =
        estanteriaDao.obtenerTodasLasEstanterias()
    fun obtenerEstanteriasConLibros(): Flow<List<EstanteriaConLibros>> =
        estanteriaDao.obtenerEstanteriasConLibros()
    fun obtenerEstanteriaConLibrosPorId(idEstanteria: Int): Flow<EstanteriaConLibros> =
        estanteriaDao.obtenerEstanteriaConLibrosPorId(idEstanteria)
    fun obtenerIdsEstanteriasDeLibro(idLibro: Int): Flow<List<Int>> =
        estanteriaDao.obtenerIdsEstanteriasDeLibro(idLibro)

    // Sesion de lectura
    suspend fun insertarSesionLectura(sesionLectura: SesionLectura): Long =
        sesionLecturaDao.insertarSesionLectura(sesionLectura)
    suspend fun actualizarSesionLectura(sesionLectura: SesionLectura) =
        sesionLecturaDao.actualizarSesionLectura(sesionLectura)
    suspend fun eliminarSesionLectura(sesionLectura: SesionLectura) =
        sesionLecturaDao.eliminarSesionLectura(sesionLectura)

    fun obtenerTodasLasSesiones(): Flow<List<SesionLectura>> =
        sesionLecturaDao.obtenerTodasLasSesiones()
    fun obtenerSesionesPorLibro(idLibro: Int): Flow<List<SesionLectura>> =
        sesionLecturaDao.obtenerSesionesPorLibro(idLibro)
    fun obtenerSesionesEnRango(inicio: Long, fin: Long): Flow<List<SesionLectura>> =
        sesionLecturaDao.obtenerSesionesEnRango(inicio, fin)
    fun obtenerTotalMinutosLeidos(): Flow<Int?> =
        sesionLecturaDao.obtenerTotalMinutosLeidos()
    fun obtenerPaginasDesde(desdeFecha: Long): Flow<Int?> =
        sesionLecturaDao.obtenerPaginasDesde(desdeFecha)

    // Mascota
    suspend fun guardarOActualizarMascota(mascota: Mascota) =
        mascotaDao.guardarOActualizarMascota(mascota)
    fun obtenerMascota(): Flow<Mascota> = mascotaDao.obtenerMascota()
    suspend fun obtenerMascotaUnaVez(): Mascota? =
        mascotaDao.obtenerMascotaUnaVez()
    suspend fun actualizarEstadoAnimo(estadoAnimo: String) =
        mascotaDao.actualizarEstadoAnimo(estadoAnimo)

    // Retos
    suspend fun insertarReto(reto: Reto): Long = retoDao.insertarReto(reto)
    suspend fun actualizarReto(reto: Reto) = retoDao.actualizarReto(reto)
    suspend fun eliminarReto(reto: Reto) = retoDao.eliminarReto(reto)
    fun obtenerTodosLosRetos(): Flow<List<Reto>> = retoDao.obtenerTodosLosRetos()
    fun obtenerRetosActivos(): Flow<List<Reto>> = retoDao.obtenerRetosActivos()
    fun obtenerRetosCompletados(): Flow<List<Reto>> = retoDao.obtenerRetosCompletados()
    suspend fun actualizarProgresoReto(idReto: Int, nuevoProgreso: Int, completado: Boolean) =
        retoDao.actualizarProgresoReto(idReto, nuevoProgreso, completado)

    // Google Books API
    suspend fun buscarLibrosEnApi(consulta: String): List<Libro> {
        val respuesta = RetrofitClient.api.buscarLibros(
            consulta = consulta,
            apiKey = BuildConfig.GOOGLE_BOOKS_API_KEY
        )
        return respuesta.items?.map { it.toLibro() } ?: emptyList()
    }

    suspend fun buscarPorIsbnEnApi(isbn: String): Libro? {
        val respuesta = RetrofitClient.api.buscarLibros(
            consulta = "isbn:$isbn",
            maxResults = 1,
            apiKey = BuildConfig.GOOGLE_BOOKS_API_KEY
        )

        return respuesta.items?.firstOrNull()?.toLibro()
    }
}