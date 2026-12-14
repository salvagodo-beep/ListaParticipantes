package com.example.listaparticipantes

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Delete
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface JugadorDao {

    @Insert
    suspend fun insertar(jugador: Jugador)

    @Update
    suspend fun actualizar(jugador: Jugador)

    @Delete
    suspend fun eliminar(jugador: Jugador)


    @Query("SELECT * FROM jugadores ORDER BY nombre ASC")
    fun obtenerJugadores(): Flow<List<Jugador>>

}
