package com.litnook.data.local

import android.content.Context
import android.net.Uri
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Gestiona la exportación e importación de la base de datos local en formato JSON mediante SAF
 */
class BackUpManager (
    private val context: Context,
    private val gson: Gson = GsonBuilder().setPrettyPrinting().create()
){

    /**
     * Serializa [datos] a JSON y lo escribe en la ruta elegida por el usuario ([uri])
     */
    suspend fun exportarJson(uri: Uri, datos: BackUpData): Result<Unit> =
        withContext(Dispatchers.IO) {
        runCatching {
            val json = gson.toJson(datos)
            context.contentResolver.openOutputStream(uri)?.use { stream ->
                stream.write(json.toByteArray(Charsets.UTF_8))
            } ?: error("No se pudo abrir el flujo de escritura.")
        }
    }

    /**  Lee un archivo JSON desde [uri] y lo des-serializa en un objeto [BackUpData]*/
    suspend fun importarJson(uri: Uri): Result<BackUpData> =
        withContext(Dispatchers.IO) {
            runCatching {
                val json = context.contentResolver.openInputStream(uri)?.bufferedReader()
                    ?.use { it.readText() }
                    ?: error("No se pudo abrir el archivo seleccionado.")

                gson.fromJson(json, BackUpData::class.java)
                    ?: error("El archivo JSON está vacío o tiene un formato inválido.")
            }
        }
}