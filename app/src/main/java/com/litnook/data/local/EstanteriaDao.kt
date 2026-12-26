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

/**
 * DAO que gestiona la persistencia de [Estanteria], las relaciones N:M
 * en `libro_estanteria` y las consultas combinadas con [EstanteriaConLibros].
 */
@Dao
interface EstanteriaDao {
    /**
     * Inserta una nueva estantería o reemplaza una existente en caso de conflicto.
     *
     * @param estanteria Entidad de estantería a guardar.
     * @return Identificador (`Long`) asignado a la fila insertada.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarEstanteria(estanteria: Estanteria): Long
    /**
     * Actualiza los datos de una estantería ya existente.
     *
     * @param estanteria Estantería con los valores modificados.
     */
    @Update
    suspend fun actualizarEstanteria(estanteria: Estanteria)
    /**
     * Elimina una estantería de la base de datos.
     *
     * @param estanteria Estantería a borrar.
     */
    @Delete
    suspend fun eliminarEstanteria(estanteria: Estanteria)

    /**
     * Obtiene todas las estanterías ordenadas alfabéticamente por nombre.
     *
     * @return [Flow] reactivo con la lista de [Estanteria].
     */
    @Query("SELECT * FROM estanteria ORDER BY nombre ASC")
    fun obtenerTodasLasEstanterias(): Flow<List<Estanteria>>


    /**
     * Vincula un libro a una estantería en la tabla puente, ignorando duplicados.
     *
     * @param relacion Entidad intermedia [LibroEstanteria] con ambos identificadores.
     */
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertarLibroEnEstanteria(relacion: LibroEstanteria)

    /**
     * Elimina el vínculo entre un libro y una estantería.
     *
     * @param relacion Entidad intermedia [LibroEstanteria] a eliminar.
     */
    @Delete
    suspend fun eliminarLibroDeEstanteria(relacion: LibroEstanteria)

    /**
     * Obtiene todas las estanterías junto con los libros asociados a cada una.
     *
     * @return [Flow] reactivo con la lista de [EstanteriaConLibros].
     */
    @Transaction
    @Query("SELECT * FROM estanteria ORDER BY nombre ASC")
    fun obtenerEstanteriasConLibros(): Flow<List<EstanteriaConLibros>>

    /**
     * Obtiene una estantería concreta junto con sus libros asociados.
     *
     * @param idEstanteria Identificador de la estantería.
     * @return [Flow] reactivo con la proyección [EstanteriaConLibros].
     */
    @Transaction
    @Query("SELECT * FROM estanteria WHERE idEstanteria = :idEstanteria")
    fun obtenerEstanteriaConLibrosPorId(idEstanteria: Int): Flow<EstanteriaConLibros>

    /**
     * Obtiene los identificadores de las estanterías a las que pertenece un libro.
     *
     * @param idLibro Identificador del libro.
     * @return [Flow] reactivo con la lista de `idEstanteria`.
     */
    @Query("SELECT idEstanteria FROM libro_estanteria WHERE idLibro = :idLibro")
    fun obtenerIdsEstanteriasDeLibro(idLibro: Int): Flow<List<Int>>
}