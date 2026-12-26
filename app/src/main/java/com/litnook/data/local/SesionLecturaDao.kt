package com.litnook.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.litnook.domain.Libro
import com.litnook.domain.SesionLectura
import kotlinx.coroutines.flow.Flow

/**
 * DAO que gestiona la persistencia y consulta de entidades [SesionLectura]
 * en la tabla `sesion_lectura`.
 *
 * Proporciona operaciones CRUD básicas, historiales reactivos y consultas agregadas
 * para calcular estadísticas de lectura, rachas y progreso.
 */
@Dao
interface SesionLecturaDao {
    /**
     * Inserta una nueva sesión de lectura o reemplaza una existente en caso de conflicto.
     *
     * @param sesionLectura Sesión de lectura a persistir.
     * @return Identificador (`Long`) asignado a la fila insertada.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarSesionLectura(sesionLectura: SesionLectura): Long

    /**
     * Actualiza los datos de una sesión de lectura ya existente.
     *
     * @param sesionLectura Sesión con los valores modificados.
     */
    @Update
    suspend fun actualizarSesionLectura(sesionLectura: SesionLectura)

    /**
     * Elimina una sesión de lectura de la base de datos.
     *
     * @param sesionLectura Sesión a borrar.
     */
    @Delete
    suspend fun eliminarSesionLectura(sesionLectura: SesionLectura)

    /**
     * Obtiene el historial completo de sesiones ordenadas de la más reciente a la más antigua.
     *
     * @return [Flow] reactivo con la lista de [SesionLectura].
     */
    @Query("SELECT * FROM sesion_lectura ORDER BY fecha DESC")
    fun obtenerTodasLasSesiones(): Flow<List<SesionLectura>>

    /**
     * Obtiene el historial de sesiones asociadas a un [Libro] concreto, ordenadas por fecha descendente.
     *
     * @param idLibro Identificador del libro.
     * @return [Flow] reactivo con las sesiones vinculadas a ese libro.
     */
    @Query("SELECT * FROM sesion_lectura WHERE idLibro = :idLibro ORDER BY fecha DESC")
    fun obtenerSesionesPorLibro(idLibro: Int): Flow<List<SesionLectura>>

    /**
     * Obtiene las sesiones registradas dentro de un rango temporal (orden ascendente por fecha).
     *
     * @param inicio Marca de tiempo inicial (en milisegundos, inclusive).
     * @param fin Marca de tiempo final (en milisegundos, inclusive).
     * @return [Flow] reactivo con las sesiones del intervalo.
     */
    @Query("SELECT * FROM sesion_lectura WHERE fecha BETWEEN :inicio AND :fin  ORDER BY fecha ASC")
    fun obtenerSesionesEnRango(inicio: Long, fin: Long): Flow<List<SesionLectura>>

    /**
     * Calcula el total acumulado de minutos leídos en todo el historial.
     *
     * @return [Flow] con la suma total de minutos, o `null` si no hay sesiones registradas.
     */
    @Query("SELECT SUM(minutosLeidos) FROM sesion_lectura")
    fun obtenerTotalMinutosLeidos(): Flow<Int?>

    /**
     * Calcula el total de páginas avanzadas desde una fecha concreta (inclusive).
     *
     * @param desdeFecha Marca de tiempo de corte (en milisegundos).
     * @return [Flow] con la suma de páginas avanzadas, o `null` si no hay registros en el periodo.
     */
    @Query("SELECT SUM(paginasAvanzadas) FROM sesion_lectura WHERE fecha >= :desdeFecha")
    fun obtenerPaginasDesde(desdeFecha: Long): Flow<Int?>
}