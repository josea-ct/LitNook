package com.litnook.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.litnook.domain.Libro
import kotlinx.coroutines.flow.Flow

@Dao
interface LibroDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarLibros(libro: Libro): Long

    @Update
    suspend fun actualizarLibro(libro: Libro)

    @Delete
    suspend fun eliminarLibro(libro: Libro)

    // Devolver libros ordenadores del más reciente al más antiguo
    @Query("SELECT * FROM libros ORDER BY fechaAgregado DESC")
    fun obtenerTodoLosLibros(): Flow<List<Libro>>

    // Filtrar por estado ("LEYENDO", "POR_LEER", "LEIDO", "QUIERO_LEER")
    @Query("SELECT * FROM libros WHERE estadoLectura = :estado ORDER BY fechaAgregado")
    fun obtenerLibrosPorEstado(estado: String): Flow<List<Libro>>

    // Busca un libro concreto por su ID para la pantalla de Detalle
    @Query("SELECT * FROM libros WHERE idLibro = :idLibro")
    fun obtenerLibroPorId(idLibro: Int): Flow<Libro?>

    // Comprueba si un libro ya está guardado en la biblioteca
    @Query("SELECT *  FROM libros WHERE googleBookId = :googleBookId LIMIT 1")
    suspend fun buscarPorGoogleBookId(googleBookId: String): Libro?
}