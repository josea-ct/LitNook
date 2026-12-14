package com.litnook.domain

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (tableName = "mascota")
data class Mascota (
    @PrimaryKey
    val idMascota: Int = 0,
    val nivel: Int = 0,
    val experiencia: Int = 0,
    val estadoAnimo: String = ESTADO_FELIZ,
    val rachaDias: Int = 0,
    val ultimaInteraccion: Long = System.currentTimeMillis()
) {
    companion object {
        const val ESTADO_FELIZ = "FELIZ"
        const val ESTADO_LEYENDO = "LEYENDO"
        const val ESTADO_DORMIDO = "DORMIDO"
        const val ESTADO_TRISTE = "TRISTE"
    }
}