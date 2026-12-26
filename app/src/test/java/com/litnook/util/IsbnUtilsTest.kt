package com.litnook.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class IsbnUtilsTest {

    // --- ISBN-13 ---

    @Test
    fun `esIsbn13Valido acepta ISBN-13 con prefijo 978 y digito de control correcto`() {
        // 978-0-13-235088-4 (Clean Code)
        assertTrue(IsbnUtils.esIsbn13Valido("9780132350884"))
    }

    @Test
    fun `esIsbn13Valido acepta ISBN-13 con prefijo 979 valido`() {
        // 979-10-90636-07-1
        assertTrue(IsbnUtils.esIsbn13Valido("9791090636071"))
    }

    @Test
    fun `esIsbn13Valido rechaza digito de control incorrecto`() {
        assertFalse(IsbnUtils.esIsbn13Valido("9780132350889"))
    }

    @Test
    fun `esIsbn13Valido rechaza prefijo que no sea 978 ni 979`() {
        assertFalse(IsbnUtils.esIsbn13Valido("8400132350884"))
    }

    // --- ISBN-10 ---

    @Test
    fun `esIsbn10Valido acepta ISBN-10 numerico valido`() {
        // 0132350882 (Clean Code)
        assertTrue(IsbnUtils.esIsbn10Valido("0132350882"))
    }

    @Test
    fun `esIsbn10Valido acepta ISBN-10 terminado en X`() {
        // 043942089X (Harry Potter)
        assertTrue(IsbnUtils.esIsbn10Valido("043942089X"))
    }

    @Test
    fun `esIsbn10Valido rechaza digito de control invalido`() {
        assertFalse(IsbnUtils.esIsbn10Valido("0132350883"))
    }

    // --- Normalización y conversión ---

    @Test
    fun `normalizarIsbnLibro limpia guiones y espacios en ISBN-13`() {
        val resultado = IsbnUtils.normalizarIsbnLibro("  978-0-13-235088-4 ")
        assertEquals("9780132350884", resultado)
    }

    @Test
    fun `normalizarIsbnLibro convierte ISBN-10 con X a ISBN-13 valido`() {
        val normalizado = IsbnUtils.normalizarIsbnLibro("0-439-42089-x")
        assertNotNull(normalizado)
        assertEquals(13, normalizado!!.length)
        assertTrue(IsbnUtils.esIsbn13Valido(normalizado))
    }

    @Test
    fun `normalizarIsbnLibro devuelve null para entradas vacias o no-ISBN`() {
        assertNull(IsbnUtils.normalizarIsbnLibro(null))
        assertNull(IsbnUtils.normalizarIsbnLibro(""))
        assertNull(IsbnUtils.normalizarIsbnLibro("   "))
        assertNull(IsbnUtils.normalizarIsbnLibro("12345"))
    }
}