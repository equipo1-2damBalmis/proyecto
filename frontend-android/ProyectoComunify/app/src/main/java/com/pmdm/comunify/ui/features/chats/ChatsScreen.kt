package com.pmdm.comunify.ui.features.chats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pmdm.comunify.ui.theme.ComunifyBorderStrong
import com.pmdm.comunify.ui.theme.ComunifyCard
import com.pmdm.comunify.ui.theme.ComunifyCream
import com.pmdm.comunify.ui.theme.ComunifyNavy
import com.pmdm.comunify.ui.theme.ComunifyTeal
import com.pmdm.comunify.ui.theme.ComunifyTextSecondary
import com.pmdm.comunify.ui.theme.ComunifyTheme

// ============================================================
// Sección Chats (Sprint 3: solo UI, textos de ejemplo en el composable)
// Autor: Lucas Megías
//
// ChatsSeccion es el prototipo navegable: muestra la lista de canales
// y, al pulsar uno, su conversación. La flecha atrás vuelve a la lista.
// En el Sprint 4 esto pasará a ui/navigation y los datos al ViewModel.
// ============================================================

@Composable
fun ChatsSeccion(
    onTabSelected: (ChatsTab) -> Unit = {}
) {
    var canalAbierto by rememberSaveable { mutableStateOf<CanalChat?>(null) }

    val canal = canalAbierto
    if (canal == null) {
        ChatsScreen(
            onCanalClick = { canalAbierto = it },
            onTabSelected = onTabSelected
        )
    } else {
        ConversacionScreen(
            canal = canal,
            onVolver = { canalAbierto = null }
        )
    }
}

// ---------- Pantalla 1: lista de chats ----------

@Composable
fun ChatsScreen(
    onCanalClick: (CanalChat) -> Unit = {},
    onTabSelected: (ChatsTab) -> Unit = {}
) {
    var busqueda by rememberSaveable { mutableStateOf("") }

    Scaffold(
        containerColor = ComunifyCream,
        bottomBar = {
            ChatsBottomBar(
                tabSeleccionada = ChatsTab.CHATS,
                onTabSelected = onTabSelected
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Cabecera
            item {
                Column {
                    Text(
                        text = "COMUNIDAD RESIDENCIAL LOS OLIVOS",
                        style = MaterialTheme.typography.labelSmall,
                        color = ComunifyTeal
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Chats",
                        style = MaterialTheme.typography.headlineLarge,
                        color = ComunifyNavy
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Espacios organizados y moderados según los ámbitos de tu vivienda.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ComunifyTextSecondary
                    )
                }
            }

            // Buscador
            item {
                OutlinedTextField(
                    value = busqueda,
                    onValueChange = { busqueda = it },
                    placeholder = { Text("Buscar en mensajes y avisos") },
                    leadingIcon = {
                        Icon(imageVector = Icons.Rounded.Search, contentDescription = null)
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(24.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = ComunifyCard,
                        unfocusedContainerColor = ComunifyCard,
                        focusedBorderColor = ComunifyTeal,
                        unfocusedBorderColor = ComunifyBorderStrong,
                        unfocusedLeadingIconColor = ComunifyTextSecondary,
                        focusedLeadingIconColor = ComunifyTeal,
                        unfocusedPlaceholderColor = ComunifyTextSecondary
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Los 4 canales fijos, en este orden
            item {
                CanalItem(
                    canal = CanalChat.PRESIDENTE,
                    autor = "Antonio (Presidente)",
                    ultimoMensaje = "El técnico del ascensor viene el lunes a las 10:00.",
                    hora = "10:42",
                    noLeidos = 2,
                    onClick = { onCanalClick(CanalChat.PRESIDENTE) }
                )
            }
            item {
                CanalItem(
                    canal = CanalChat.BLOQUE,
                    autor = "Laura · 3ºB",
                    ultimoMensaje = "¿Alguien más tiene problemas con la luz del portal?",
                    hora = "09:15",
                    noLeidos = 5,
                    onClick = { onCanalClick(CanalChat.BLOQUE) }
                )
            }
            item {
                CanalItem(
                    canal = CanalChat.COMUNIDAD,
                    autor = "Javier · 1ºA",
                    ultimoMensaje = "Recordad que el jueves a las 19:00 hay reunión en el local.",
                    hora = "Ayer",
                    noLeidos = 0,
                    onClick = { onCanalClick(CanalChat.COMUNIDAD) }
                )
            }
            item {
                CanalItem(
                    canal = CanalChat.AVISOS,
                    autor = "Administrador",
                    ultimoMensaje = "Derrama aprobada para la reparación de la fachada",
                    hora = "Lun",
                    noLeidos = 1,
                    onClick = { onCanalClick(CanalChat.AVISOS) }
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ChatsScreenPreview() {
    ComunifyTheme {
        ChatsScreen()
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ChatsSeccionPreview() {
    ComunifyTheme {
        ChatsSeccion()
    }
}
