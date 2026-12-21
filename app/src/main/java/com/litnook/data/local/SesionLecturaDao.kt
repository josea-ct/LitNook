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

@Dao
interface SesionLecturaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarSesionLectura(sesionLectura: SesionLectura): Long

    @Update
    suspend fun actualizarSesionLectura(sesionLectura: SesionLectura)

    @Delete
    suspend fun eliminarSesionLectura(sesionLectura: SesionLectura)

    // Historial completo de sesiones (pantalla de enfoque)
    @Query("SELECT * FROM sesion_lectura ORDER BY fecha DESC")
    fun obtenerTodasLasSesiones(): Flow<List<SesionLectura>>

    // Historial de sesiones de un libro concreto
    @Query("SELECT * FROM sesion_lectura WHERE idLibro = :idLibro ORDER BY fecha DESC")
    fun obtenerSesionesPorLibro(idLibro: Int): Flow<List<SesionLectura>>

    // Sesiones en un rango de fechas
    @Query("SELECT * FROM sesion_lectura WHERE fecha BETWEEN :inicio AND :fin  ORDER BY fecha ASC")
    fun obtenerSesionesEnRango(inicio: Long, fin: Long): Flow<List<SesionLectura>>

    // Total de minutos leídos en toda la historia
    @Query("SELECT SUM(minutosLeidos) FROM sesion_lectura")
    fun obtenerTotalMinutosLeidos(): Flow<Int?>

    // Total de páginas avanzadas
    @Query("SELECT SUM(paginasAvanzadas) FROM sesion_lectura WHERE fecha >= :desdeFecha")
    fun obtenerPaginasDesde(desdeFecha: Long): Flow<Int?>
}