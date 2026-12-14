package com.example.listaparticipantes

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class EquipoViewModel(application: Application) :
    AndroidViewModel(application) {

    private val dao = EquipoDatabase.obtener(application).jugadorDao()

    val jugadores: StateFlow<List<Jugador>> =
        dao.obtenerJugadores().stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun anadirJugador(nombre: String, nick: String) {
        viewModelScope.launch {
            dao.insertar(
                Jugador(
                    nombre = nombre,
                    nick = nick,
                    edad = 0,
                    posicion = "Sin especificar"
                )
            )
        }
    }

    fun eliminarJugador(jugador: Jugador) {
        viewModelScope.launch {
            dao.eliminar(jugador)
        }
    }
}
