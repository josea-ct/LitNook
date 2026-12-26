package com.litnook.data.local

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.JsonSyntaxException
import com.litnook.domain.Estanteria
import com.litnook.domain.Libro
import com.litnook.domain.LibroEstanteria
import com.litnook.domain.Mascota
import com.litnook.domain.Reto
import com.litnook.domain.SesionLectura
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BackupManagerTest {

    private val gson: Gson = GsonBuilder().setPrettyPrinting().create()

    @Test
    fun `serializar y deserializar conserva todos los datos del BackupData`() {
        val libroPrueba = Libro(
            idLibro = 1,
            googleBookId = "gb_123",
            isbn = "9788401352836",
            titulo = "El nombre del viento",
            autor = "Patrick Rothfuss",
            portadaUrl = "https://example.com/portada.jpg",
            paginasTotales = 872,
            paginasLeidas = 340,
            estadoLectura = Libro.ESTADO_LEYENDO,
            valoracion = 4.8f,
            fechaAgregado = 1700000000000L
        )

        val estanteriaPrueba = Estanteria(
            idEstanteria = 1,
            nombre = "Fantasía",
            colorIcono = "#7B5EA7"
        )

        val relacionPrueba = LibroEstanteria(
            idLibro = 1,
            idEstanteria = 1
        )

        val sesionPrueba = SesionLectura(
            idSesion = 1,
            idLibro = 1,
            fecha = 1700001000000L,
            minutosLeidos = 45,
            paginasAvanzadas = 30
        )

        val mascotaPrueba = Mascota(
            idMascota = 1,
            nivel = 3,
            experiencia = 150,
            estadoAnimo = "FELIZ",
            rachaDias = 6
        )

        val retoPrueba = Reto(
            idReto = 1,
            titulo = "Leer 12 libros este año",
            objetivoCantidad = 100,
            fechaFin = System.currentTimeMillis()
        )

        val backupOriginal = BackUpData(
            version = 1,
            fechaExportacion = 1700002000000L,
            libros = listOf(libroPrueba),
            estanterias = listOf(estanteriaPrueba),
            libroEstanteria = listOf(relacionPrueba),
            sesiones = listOf(sesionPrueba),
            mascota = mascotaPrueba,
            retos = listOf(retoPrueba)
        )

        // 1. Convertir a JSON
        val json = gson.toJson(backupOriginal)
        assertTrue("El JSON generado debe contener el título del libro", json.contains("El nombre del viento"))

        // 2. Reconstruir desde JSON
        val backupRestaurado = gson.fromJson(json, BackUpData::class.java)

        // 3. Verificar que todo coincide exactamente
        assertNotNull(backupRestaurado)
        assertEquals(backupOriginal, backupRestaurado)
    }

    @Test(expected = JsonSyntaxException::class)
    fun `deserializar json corrupto lanza JsonSyntaxException`() {
        val jsonInvalido = "{ \"libros\": [ { \"titulo\": \"roto } ] }"
        gson.fromJson(jsonInvalido, BackUpData::class.java)
    }

    @Test
    fun `deserializar json vacio devuelve null`() {
        val backup = gson.fromJson("", BackUpData::class.java)
        assertEquals(null, backup)
    }
}