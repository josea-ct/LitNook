package com.litnook.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.litnook.domain.Estanteria
import com.litnook.domain.EstanteriaConLibros
import com.litnook.domain.LibroEstanteria
import kotlinx.coroutines.flow.Flow

@Dao
interface EstanteriaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarEstanteria(estanteria: Estanteria): Long

    @Update
    suspend fun actualizarEstanteria(estanteria: Estanteria)

    @Delete
    suspend fun eliminarEstanteria(estanteria: Estanteria)

    @Query("SELECT * FROM estanteria ORDER BY nombre ASC")
    fun obtenerTodasLasEstanterias(): Flow<List<Estanteria>>


    // Gestión de la tabla puente
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertarLibroEnEstanteria(relacion: LibroEstanteria)

    @Delete
    suspend fun eliminarLibroDeEstanteria(relacion: LibroEstanteria)

    // Consultas
    @Transaction
    @Query("SELECT * FROM estanteria ORDER BY nombre ASC")
    fun obtenerEstanteriasConLibros(): Flow<List<EstanteriaConLibros>>

    // Devuelve una estantería concreta con sus libros
    @Transaction
    @Query("SELECT * FROM estanteria WHERE idEstanteria = :idEstanteria")
    fun obtenerEstanteriaConLibrosPorId(idEstanteria: Int): Flow<EstanteriaConLibros>

    // Devuelve los ID de las estanterías a las que pertenece un libro
    @Query("SELECT idEstanteria FROM libro_estanteria WHERE idLibro = :idLibro")
    fun obtenerIdsEstanteriasDeLibro(idLibro: Int): Flow<List<Int>>
}