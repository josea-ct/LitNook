package com.litnook

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.litnook.data.local.EstanteriaDao
import com.litnook.data.local.LibroDao
import com.litnook.data.local.LitNookDatabase
import com.litnook.domain.Estanteria
import com.litnook.domain.Libro
import com.litnook.domain.LibroEstanteria
import junit.framework.TestCase.assertNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class EstanteriaDaoTest {

    private lateinit var db: LitNookDatabase
    private lateinit var estanteriaDao: EstanteriaDao
    private lateinit var libroDao: LibroDao

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, LitNookDatabase::class.java)
            .allowMainThreadQueries()
            .build()

        estanteriaDao = db.estanteriaDao()
        libroDao = db.libroDao()
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun insertarYObtenerEstanteria() = runTest {
        val id = estanteriaDao.insertarEstanteria(
            Estanteria(nombre = "Favoritos", colorIcono = "#FFAA00")
        ).toInt()

        val estanterias = estanteriaDao.obtenerTodasLasEstanterias().first()

        assertEquals(1, estanterias.size)
        assertEquals(id, estanterias.first().idEstanteria)
        assertEquals("Favoritos", estanterias.first().nombre)
    }

    @Test
    fun vincularLibroAEstanteria_ignoraDuplicadosYDevuelveRelacion() = runTest {
        val idEstanteria = estanteriaDao.insertarEstanteria(
            Estanteria(nombre = "Fantasía", colorIcono = "#5D4037")
        ).toInt()

        val idLibro = libroDao.insertarLibro(
            Libro(
                googleBookId = "gb-1",
                isbn = "9780000000001",
                titulo = "El nombre del viento",
                autor = "Patrick Rothfuss",
                paginasTotales = 662
            )
        ).toInt()

        val relacion = LibroEstanteria(idLibro = idLibro, idEstanteria = idEstanteria)
        estanteriaDao.insertarLibroEnEstanteria(relacion)
        estanteriaDao.insertarLibroEnEstanteria(relacion) // No debe fallar ni duplicar

        val estanteriaConLibros = estanteriaDao
            .obtenerEstanteriaConLibrosPorId(idEstanteria)
            .first()

        assertNotNull(estanteriaConLibros)
        assertEquals(1, estanteriaConLibros?.libros?.size)
        assertEquals("El nombre del viento", estanteriaConLibros?.libros?.first()?.titulo)
    }
}