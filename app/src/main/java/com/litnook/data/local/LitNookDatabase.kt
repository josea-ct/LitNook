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
    abstract fun libroDao(): LibroDao
    abstract fun estanteriaDao(): EstanteriaDao
    abstract fun sesionLecturaDao(): SesionLecturaDao
    abstract fun mascotaDao(): MascotaDao
    abstract fun retoDao(): RetoDao

    companion object  {
        @Volatile
        private var INSTANCE: LitNookDatabase? = null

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