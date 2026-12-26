package com.litnook.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.litnook.domain.Estanteria
import com.litnook.domain.Libro
import com.litnook.domain.LibroEstanteria
import com.litnook.domain.Mascota
import com.litnook.domain.Reto
import com.litnook.domain.SesionLectura

/**
 * Base de datos local de Room para la aplicación **LitNook** (`litnook_database`).
 *
 * Centraliza las entidades del modelo de datos ([Libro], [Estanteria], [LibroEstanteria],
 * [SesionLectura], [Mascota] y [Reto]) y expone los DAOs correspondientes para el
 * acceso reactivo y transaccional en un enfoque *local-first*.
 */
@Database(
    entities = [
        Libro::class,
        Estanteria::class,
        LibroEstanteria::class,
        SesionLectura::class,
        Mascota::class,
        Reto::class
    ],
    version = 1,
    exportSchema = false
)
abstract class LitNookDatabase : RoomDatabase() {

    // Conexión con los DAO
    /** @return DAO para operaciones sobre [Libro]. */
    abstract fun libroDao(): LibroDao
    /** @return DAO para operaciones sobre [Estanteria] y relaciones N:M con [LibroEstanteria]. */
    abstract fun estanteriaDao(): EstanteriaDao
    /** @return DAO para el registro y consulta de [SesionLectura]. */
    abstract fun sesionLecturaDao(): SesionLecturaDao
    /** @return DAO para gestionar el estado de la mascota [Mascota]. */
    abstract fun mascotaDao(): MascotaDao
    /** @return DAO para gestionar los objetivos de [Reto]. */
    abstract fun retoDao(): RetoDao

    /**
     * Proveedor *Singleton* thread-safe para obtener la instancia única de [LitNookDatabase].
     */
    companion object  {
        /** Instancia cacheada; `volatile` garantiza visibilidad entre hilos. */
        @Volatile
        private var INSTANCE: LitNookDatabase? = null

        /**
         * Devuelve la instancia única de [LitNookDatabase], creándola si aún no existe.
         *
         * @param context Contexto de Android; se utiliza `applicationContext` para evitar fugas de memoria.
         * @return Instancia inicializada de [LitNookDatabase].
         */
        fun getDatabase(context: Context): LitNookDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    LitNookDatabase::class.java,
                    "litnook_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}