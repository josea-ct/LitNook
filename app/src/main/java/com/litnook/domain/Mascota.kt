package com.litnook.domain

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Representa el estado de la mascota virtual persistido en la tabla `mascota` de Room.
 *
 * Refleja la gamificación asociada al hábito de lectura (nivel, experiencia, racha y ánimo).
 *
 * @property idMascota Identificador único de la mascota.
 * @property nivel Nivel actual alcanzado por la mascota.
 * @property experiencia Experiencia total acumulada.
 * @property estadoAnimo Estado de ánimo actual; se recomienda usar [ESTADO_FELIZ],
 * [ESTADO_LEYENDO], [ESTADO_DORMIDO] o [ESTADO_TRISTE].
 * @property rachaDias Cantidad de días consecutivos con actividad de lectura.
 * @property ultimaInteraccion Marca de tiempo (en milisegundos) de la última interacción registrada.
 */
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
    /**
     * Estados de ánimo admitidos para [estadoAnimo].
     */
    companion object {
        const val ESTADO_FELIZ = "FELIZ"
        const val ESTADO_LEYENDO = "LEYENDO"
        const val ESTADO_DORMIDO = "DORMIDO"
        const val ESTADO_TRISTE = "TRISTE"
    }
}