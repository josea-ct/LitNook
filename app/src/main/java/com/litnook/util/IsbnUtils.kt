package com.litnook.util

/** Utilidades para limpiar, normalizar y validar códigos ISBN de libros físicos*/
object IsbnUtils {

    /**
     * Limpia guiones y espacios y devuelve un ISBN-13 válido o `null`
     * si el código no corresponde a un libro
     */
    fun normalizarIsbnLibro(rawValue: String?): String? {
        if (rawValue.isNullOrBlank()) return null

        val limpio = rawValue
            .trim()
            .replace("-", "")
            .replace(" ", "")
            .uppercase()

        return when {
            esIsbn13Valido(limpio) -> limpio
            esIsbn10Valido(limpio) -> convertirIsbn10A13(limpio)
            else -> null
        }
    }


    /**
     * Comprueba si [codigo] es un ISBN-13 válido (prefijos `978` o `979`) gracias al dígito de control.
     */
    fun esIsbn13Valido(codigo: String): Boolean {
        if (codigo.length != 13 || !codigo.all { it.isDigit() }) return false
        if  (!codigo.startsWith("978") && !codigo.startsWith("979")) return false

        /*
            Comprobación matemática de la validez del ISBN-13

            El último dígito es un dígito de control, que se calcula de la siguiente forma:
            Se multiplican los primeros 12 números por 1 o 3 dependiendo de si su posición es par o impar
            y se suman.

            Después se comprueba con el cálcula (10 - (suma % 10)) % 10 el dígito esperado. Si no
            coincide con el último dígito del ISBN, se retorna `false`, si coincide, `true`
         */
        val suma = codigo.take(12).mapIndexed { index, ch ->
            val digito = ch.digitToInt()
            if (index % 2 == 0)  digito else digito * 3
        }.sum()

        val digitoControl = (10 - (suma % 10)) % 10
        return digitoControl == codigo.last().digitToInt()
    }

    /**
     * Comprueba si [codigo] es un ISBN-10 válido.
     */
    fun esIsbn10Valido(codigo: String): Boolean {
        if (codigo.length != 10) return false
        if (!codigo.take(9).all { it.isDigit() }) return false

        val ultimoDigito = codigo.last()
        if (!ultimoDigito.isDigit() && ultimoDigito != 'X') return false

        /*
            Se multiplican los 9 primeros dígitos por su posición y se suman.
            Se calcula el resto de la suma de dígitos entre 11, si el resto es 10,
            el dígito de control es (X), en caso contrario, es ese mismo dígito (resto.digitToChar())
         */
        val suma = codigo.take(9).mapIndexed { index, ch ->
            (index + 1) * ch.digitToInt()
        }.sum()

        val resto = suma % 11
        val esperado = if (resto == 10) 'X' else resto.digitToChar()
        return ultimoDigito == esperado
    }

    /**
     * Convierte de ISBN-10 a ISBN-13
     */
    private fun convertirIsbn10A13(isbn10: String): String? {
        val base = "978" + isbn10.take(9)
        val suma = base.mapIndexed { index, ch ->
            val digito  = ch.digitToInt()
            if (index % 2 == 0) digito else digito * 3
        }.sum()

        val digitoControl = (10 - (suma % 10)) % 10
        return base + digitoControl
    }
}