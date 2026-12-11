package com.example.listaparticipantes

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateListOf

class EquipoViewModel : ViewModel() {

    val jugadores = mutableStateListOf<Jugador>()

    init {
        jugadores.addAll(
            listOf(
                Jugador(1, "AlexPro", "AlexPro", "Atacante", R.drawable.jugador1),
                Jugador(2, "ShadowX", "ShadowX", "Defensor", R.drawable.jugador2),
                Jugador(3, "MartaGG", "MartaGG", "Soporte", R.drawable.jugador3),
                Jugador(4, "Destroyer", "Destroyer", "Atacante", R.drawable.jugador4),
                Jugador(5, "Martha", "Martha", "Central", R.drawable.jugador5)
            )
        )
    }

    fun anadirJugador(jugador: Jugador) {
        jugadores.add(jugador)
    }

    fun eliminarJugador(jugador: Jugador) {
        jugadores.remove(jugador)
    }
}
