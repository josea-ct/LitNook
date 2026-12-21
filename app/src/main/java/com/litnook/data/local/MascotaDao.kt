package com.litnook.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.litnook.domain.Mascota
import kotlinx.coroutines.flow.Flow

@Dao
interface MascotaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarOActualizarMascota(mascota: Mascota)

    // Observa en tiempo real a Nook
    @Query("SELECT * FROM mascota WHERE idMascota = 1")
    fun obtenerMascota(): Flow<Mascota>

    // Lectura sin Flow
    @Query("SELECT * FROM mascota WHERE idMascota = 1")
    suspend fun obtenerMascotaUnaVez(): Mascota?

    // Actualiza solo el estado de ánimo
    @Query("UPDATE mascota SET estadoAnimo = :nuevoEstadoAnimo, ultimaInteraccion = :timestamp WHERE idMascota = 1")
    suspend fun actualizarEstadoAnimo(
        nuevoEstadoAnimo: String,
        timestamp: Long = System.currentTimeMillis()
    )
}