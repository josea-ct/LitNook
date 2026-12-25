package com.litnook.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.litnook.domain.Libro
import kotlinx.coroutines.flow.Flow
/**
 * DAO que gestiona la persistencia y consulta de entidades [Libro]
 * en la tabla `libros`.
 *
 * Incluye operaciones CRUD, listados reactivos por estado o fecha de alta y
 * comprobación de duplicados frente a la API de Google Books.
 */
@Dao
interface LibroDao {
    /**
     * Inserta un libro en la base de datos o reemplaza el existente si hay conflicto.
     *
     * @param libro Entidad [Libro] a guardar.
     * @return Identificador (`Long`) asignado a la fila insertada.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarLibros(libro: Libro): Long

    /**
     * Actualiza los datos de un libro ya guardado.
     *
     * @param libro Entidad [Libro] con los campos modificados.
     */
    @Update
    suspend fun actualizarLibro(libro: Libro)

    /**
     * Elimina un libro de la biblioteca local.
     *
     * @param libro Entidad [Libro] a borrar.
     */
    @Delete
    suspend fun eliminarLibro(libro: Libro)

    /**
     * Obtiene todos los libros ordenados del más reciente al más antiguo según su fecha de alta.
     *
     * @return [Flow] reactivo con la lista de [Libro].
     */
    @Query("SELECT * FROM libros ORDER BY fechaAgregado DESC")
    fun obtenerTodoLosLibros(): Flow<List<Libro>>

    /**
     * Filtra los libros según su estado de lectura (por ejemplo, `LEYENDO`, `POR_LEER`,
     * `LEIDO` o `QUIERO_LEER`).
     *
     * @param estado Estado de lectura por el que filtrar.
     * @return [Flow] reactivo con los libros que coinciden con el estado.
     */
    @Query("SELECT * FROM libros WHERE estadoLectura = :estado ORDER BY fechaAgregado")
    fun obtenerLibrosPorEstado(estado: String): Flow<List<Libro>>

    /**
     * Busca un libro concreto por su identificador para la pantalla de detalle.
     *
     * @param idLibro Identificador único del libro.
     * @return [Flow] reactivo con el [Libro] encontrado o `null` si no existe.
     */
    @Query("SELECT * FROM libros WHERE idLibro = :idLibro")
    fun obtenerLibroPorId(idLibro: Int): Flow<Libro?>

    /**
     * Comprueba si un libro procedente de Google Books ya está guardado en la biblioteca.
     *
     * @param googleBookId Identificador del volumen en Google Books API.
     * @return El [Libro] almacenado si ya existe, o `null` en caso contrario.
     */
    @Query("SELECT *  FROM libros WHERE googleBookId = :googleBookId LIMIT 1")
    suspend fun buscarPorGoogleBookId(googleBookId: String): Libro?
}