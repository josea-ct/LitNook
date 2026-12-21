package com.litnook.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.litnook.domain.Reto
import kotlinx.coroutines.flow.Flow

@Dao
interface RetoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarReto(reto: Reto): Long

    @Update
    suspend fun actualizarReto(reto: Reto)

    @Delete
    suspend fun eliminarReto(reto: Reto)

    // Lista todos los retos ordenados por fecha de fin más próxima
    @Query("SELECT * FROM reto ORDER BY fechaFin ASC")
    fun obtenerTodosLosRetos(): Flow<List<Reto>>

    // Solos los retos en curso
    @Query("SELECT * FROM reto WHERE completado = 0 ORDER BY fechaFin ASC")
    fun obtenerRetosActivos(): Flow<List<Reto>>

    // Solo los retos superados
    @Query("SELECT * FROM reto WHERE completado = 1 ORDER BY fechaFin ASC")
    fun obtenerRetosCompletados(): Flow<List<Reto>>

    // Actualizar progreso y marca si se ha completado
    @Query("UPDATE reto SET progresoActual = :nuevoProgreso, completado = :completado WHERE idReto = :idReto")
    suspend fun actualizarProgresoReto(
        idReto: Int,
        nuevoProgreso: Int,
        completado: Boolean
    )
}