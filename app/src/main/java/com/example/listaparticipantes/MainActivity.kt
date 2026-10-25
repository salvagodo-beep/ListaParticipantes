package com.example.listaparticipantes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.listaparticipantes.ui.theme.ListaParticipantesTheme

data class Participante(
    val nombre: String,
    val alias: String,
    val profesion: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ListaParticipantesTheme {
                InscripcionTorneo()
            }
        }
    }
}

@Composable
fun InscripcionTorneo() {

    var nombre by rememberSaveable { mutableStateOf("") }
    var alias by rememberSaveable { mutableStateOf("") }
    var profesion by rememberSaveable { mutableStateOf("") }

    val participantes = remember {
        mutableStateListOf<Participante>()
    }

    val formularioValido =
        nombre.isNotBlank() &&
                alias.isNotBlank() &&
                profesion.isNotBlank()

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 12.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Text(
                text = "Inscripción al torneo",
                style = MaterialTheme.typography.titleLarge
            )

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                singleLine = true,
                shape = RoundedCornerShape(4.dp),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = alias,
                onValueChange = { alias = it },
                placeholder = { Text("Alias") },
                singleLine = true,
                shape = RoundedCornerShape(4.dp),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = profesion,
                onValueChange = { profesion = it },
                placeholder = { Text("Profesión") },
                singleLine = true,
                shape = RoundedCornerShape(4.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val nuevo = Participante(
                        nombre = nombre.trim(),
                        alias = alias.trim(),
                        profesion = profesion.trim()
                    )

                    participantes.add(nuevo)

                    nombre = ""
                    alias = ""
                    profesion = ""
                },
                enabled = formularioValido,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
            ) {
                Text("Añadir participante")
            }

            Text(
                text = "Participantes inscritos: ${participantes.size}",
                style = MaterialTheme.typography.bodySmall
            )

            if (participantes.isEmpty()) {
                Text(
                    text = "Todavía no hay participantes",
                    style = MaterialTheme.typography.bodySmall
                )
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(participantes) { participante ->
                        TarjetaParticipante(participante)
                    }
                }
            }
        }
    }
}

@Composable
fun TarjetaParticipante(participante: Participante) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(text = participante.nombre)
            Text(text = "Alias: ${participante.alias}")
            Text(text = "Profesión: ${participante.profesion}")
        }
    }
}
