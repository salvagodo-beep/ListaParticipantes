package com.example.listaparticipantes

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Jugador::class],
    version = 1,
    exportSchema = false
)
abstract class EquipoDatabase : RoomDatabase() {

    abstract fun jugadorDao(): JugadorDao

    companion object {

        @Volatile
        private var INSTANCE: EquipoDatabase? = null

        fun obtener(context: Context): EquipoDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    EquipoDatabase::class.java,
                    "equipo.db"
                ).build().also { INSTANCE = it }
            }
    }
}
