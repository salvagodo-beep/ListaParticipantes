
package com.example.listaparticipantes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay

sealed interface Ruta

data object Plantilla : Ruta
data object Alta : Ruta

class MainActivity : ComponentActivity() {

    private val equipoViewModel: EquipoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {

                val backStack = remember {
                    mutableStateListOf<Ruta>(Plantilla)
                }

                val jugadores by equipoViewModel.jugadores.collectAsState()

                NavDisplay(
                    backStack = backStack,
                    onBack = {
                        if (backStack.size > 1) {
                            backStack.removeLastOrNull()
                        }
                    },
                    entryProvider = entryProvider {

                        entry<Plantilla> {
                            PantallaPlantilla(
                                jugadores = jugadores,
                                onAnadir = {
                                    if (backStack.lastOrNull() != Alta) {
                                        backStack.add(Alta)
                                    }
                                },
                                onEliminar = { jugador ->
                                    equipoViewModel.eliminarJugador(jugador)
                                }
                            )
                        }

                        entry<Alta> {
                            PantallaAlta(
                                onGuardar = { nombre, nick ->
                                    equipoViewModel.anadirJugador(nombre, nick)
                                    backStack.removeLastOrNull()
                                },
                                onCancelar = {
                                    backStack.removeLastOrNull()
                                }
                            )
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun PantallaPlantilla(
    jugadores: List<Jugador>,
    onAnadir: () -> Unit,
    onEliminar: (Jugador) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 16.dp)
            .padding(top = 55.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "TEAM TITANS",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Integrantes: ${jugadores.size}",
            style = MaterialTheme.typography.titleMedium
        )

        Button(
            onClick = onAnadir,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Añadir jugador")
        }

        if (jugadores.isEmpty()) {

            Text("Todavía no hay jugadores. ¡Crea el primero!")

        } else {

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                items(
                    items = jugadores,
                    key = { jugador -> jugador.id }
                ) { jugador ->

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            val imagen = when (jugador.id % 5) {
                                1 -> R.drawable.jugador1
                                2 -> R.drawable.jugador2
                                3 -> R.drawable.jugador3
                                4 -> R.drawable.jugador4
                                else -> R.drawable.jugador5
                            }

                            Image(
                                painter = painterResource(id = imagen),
                                contentDescription = jugador.nombre,
                                modifier = Modifier
                                    .size(65.dp)
                                    .clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )

                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(start = 12.dp)
                            ) {

                                Text(
                                    text = jugador.nombre,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text("Nickname: ${jugador.nick}")
                                Text("Edad: ${jugador.edad}")
                                Text("Posición: ${jugador.posicion}")
                            }

                            Button(
                                onClick = { onEliminar(jugador) }
                            ) {
                                Text("Eliminar")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PantallaAlta(
    onGuardar: (String, String) -> Unit,
    onCancelar: () -> Unit
) {

    var nombre by rememberSaveable { mutableStateOf("") }
    var nick by rememberSaveable { mutableStateOf("") }
    var error by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 16.dp)
            .padding(top = 55.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "Alta de jugador",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = nombre,
            onValueChange = {
                nombre = it
                error = ""
            },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = nick,
            onValueChange = {
                nick = it
                error = ""
            },
            label = { Text("Nickname") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        if (error.isNotEmpty()) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error
            )
        }

        Button(
            onClick = {

                error = when {
                    nombre.isBlank() -> "Completa el campo Nombre"
                    nick.isBlank() -> "Completa el campo Nickname"
                    else -> ""
                }

                if (error.isEmpty()) {
                    onGuardar(nombre.trim(), nick.trim())
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar")
        }

        OutlinedButton(
            onClick = onCancelar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancelar")
        }
    }
}
