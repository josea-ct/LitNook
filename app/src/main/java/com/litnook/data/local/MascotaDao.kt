package com.litnook.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.litnook.domain.Mascota
import kotlinx.coroutines.flow.Flow

/**
 * DAO que gestiona la persistencia y el estado de la mascota virtual
 * (Nook) en la tabla `mascota`.
 *
 * Trata la entidad como un registro único global (`idMascota = 1`).
 */
@Dao
interface MascotaDao {
    /**
     * Inserta o reemplaza el registro de la mascota si ya existe.
     *
     * @param mascota Estado completo de [Mascota] a persistir.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarOActualizarMascota(mascota: Mascota)

    /**
     * Observa en tiempo real el estado de Nook.
     *
     * @return [Flow] reactivo con la entidad [Mascota].
     */
    @Query("SELECT * FROM mascota WHERE idMascota = 1")
    fun obtenerMascota(): Flow<Mascota>

    /**
     * Recupera una única lectura del estado de Nook.
     *
     * @return La [Mascota] actual o `null` si aún no se ha inicializado.
     */
    @Query("SELECT * FROM mascota WHERE idMascota = 1")
    suspend fun obtenerMascotaUnaVez(): Mascota?

    /**
     * Actualiza únicamente el estado de ánimo y la marca de tiempo de la última interacción
     * para Nook.
     *
     * @param nuevoEstadoAnimo Nuevo estado (por ejemplo, las constantes de [Mascota.Companion]).
     * @param timestamp Marca de tiempo de la interacción en milisegundos.
     */
    @Query("UPDATE mascota SET estadoAnimo = :nuevoEstadoAnimo, ultimaInteraccion = :timestamp WHERE idMascota = 1")
    suspend fun actualizarEstadoAnimo(
        nuevoEstadoAnimo: String,
        timestamp: Long = System.currentTimeMillis()
    )
}