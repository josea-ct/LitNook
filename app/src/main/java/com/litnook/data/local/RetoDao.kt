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
    /**
     * Inserta un nuevo reto en la base de datos.
     *
     * @param reto Reto a insertar en la base de datos.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarReto(reto: Reto): Long

    /**
     * Actualiza un reto ya registrado en la base de datos.
     *
     * @param reto Nuevo reto actualizado.
     */
    @Update
    suspend fun actualizarReto(reto: Reto)


    /**
     * Elimina un reto de la base de datos.
     *
     * @param reto Reto a eliminar.
     */
    @Delete
    suspend fun eliminarReto(reto: Reto)

    /**
     * Lista todos los retos ordenados por fecha de fin más próxima.
     *
     */
    @Query("SELECT * FROM reto ORDER BY fechaFin ASC")
    fun obtenerTodosLosRetos(): Flow<List<Reto>>

    /**
     * Lista los retos activos.
     */
    @Query("SELECT * FROM reto WHERE completado = 0 ORDER BY fechaFin ASC")
    fun obtenerRetosActivos(): Flow<List<Reto>>

    /**
     * Lista los retos completados.
     */
    @Query("SELECT * FROM reto WHERE completado = 1 ORDER BY fechaFin ASC")
    fun obtenerRetosCompletados(): Flow<List<Reto>>

    /**
     * Actualiza el progreso de un reto. Permite marcar si ha sido completado.
     */
    @Query("UPDATE reto SET progresoActual = :nuevoProgreso, completado = :completado WHERE idReto = :idReto")
    suspend fun actualizarProgresoReto(
        idReto: Int,
        nuevoProgreso: Int,
        completado: Boolean
    )
}