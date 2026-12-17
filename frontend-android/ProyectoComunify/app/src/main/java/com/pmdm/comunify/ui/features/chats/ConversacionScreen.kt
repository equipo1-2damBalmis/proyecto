package com.pmdm.comunify.ui.features.chats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pmdm.comunify.ui.theme.ComunifyBorder
import com.pmdm.comunify.ui.theme.ComunifyBorderStrong
import com.pmdm.comunify.ui.theme.ComunifyCard
import com.pmdm.comunify.ui.theme.ComunifyCream
import com.pmdm.comunify.ui.theme.ComunifyNavy
import com.pmdm.comunify.ui.theme.ComunifyTeal
import com.pmdm.comunify.ui.theme.ComunifyTextSecondary
import com.pmdm.comunify.ui.theme.ComunifyWell
import com.pmdm.comunify.ui.theme.ComunifyTheme
import com.pmdm.comunify.ui.theme.OnPrimary

// ---------- Pantalla 2: conversación de un canal ----------

@Composable
fun ConversacionScreen(
    canal: CanalChat,
    onVolver: () -> Unit = {}
) {
    Scaffold(
        containerColor = ComunifyCream,
        topBar = {
            ConversacionTopBar(
                canal = canal,
                subtitulo = when (canal) {
                    CanalChat.PRESIDENTE -> "Antonio Ruiz · Presidente"
                    CanalChat.BLOQUE -> "24 participantes"
                    CanalChat.COMUNIDAD -> "96 participantes"
                    CanalChat.AVISOS -> "96 participantes · Solo lectura"
                },
                onVolver = onVolver
            )
        },
        bottomBar = {
            if (canal == CanalChat.AVISOS) AvisoSoloLectura() else BarraEscribir()
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            when (canal) {
                CanalChat.PRESIDENTE -> mensajesPresidente()
                CanalChat.BLOQUE -> mensajesBloque()
                CanalChat.COMUNIDAD -> mensajesComunidad()
                CanalChat.AVISOS -> mensajesAvisos()
            }
        }
    }
}

// ---------- Mensajes de ejemplo de cada canal ----------

private fun LazyListScope.mensajesPresidente() {
    item { SeparadorFecha("Ayer") }
    item { MensajePropio("Hola Antonio, el ascensor del portal 2 vuelve a hacer un ruido raro al bajar.", "18:20") }
    item { MensajeOtro("Antonio · Presidente", "Gracias por avisar. Ya he llamado a la empresa de mantenimiento.", "18:45") }
    item { SeparadorFecha("Hoy") }
    item { MensajeOtro("Antonio · Presidente", "El técnico del ascensor viene el lunes a las 10:00.", "10:42") }
    item { MensajePropio("Perfecto, muchas gracias.", "10:50") }
}

private fun LazyListScope.mensajesBloque() {
    item { SeparadorFecha("Ayer") }
    item { MensajeOtro("Marta · 4ºC", "Anoche volvió a haber ruidos en el 2ºA hasta pasada la una.", "08:10") }
    item { MensajeOtro("Pedro · 1ºD", "Yo también los oí. Habría que comentarlo con el presidente.", "08:32") }
    item { MensajePropio("Se lo comento yo hoy por el chat del presidente.", "09:05") }
    item { SeparadorFecha("Hoy") }
    item { MensajeOtro("Laura · 3ºB", "¿Alguien más tiene problemas con la luz del portal?", "09:15") }
}

private fun LazyListScope.mensajesComunidad() {
    item { SeparadorFecha("Ayer") }
    item { MensajeOtro("Javier · 1ºA", "Recordad que el jueves a las 19:00 hay reunión en el local.", "17:30") }
    item { MensajeOtro("Carmen · 5ºA", "¿Se va a hablar de la avería del ascensor?", "17:48") }
    item { MensajePropio("Sí, está en el orden del día junto con la fachada.", "18:02") }
    item { MensajeOtro("Javier · 1ºA", "Exacto. Os pasaré el acta después de la reunión.", "18:10") }
}

private fun LazyListScope.mensajesAvisos() {
    item { SeparadorFecha("Ayer") }
    item {
        AvisoOficialCard(
            titulo = "Derrama aprobada para la reparación de la fachada",
            fecha = "Lunes, 14 de diciembre",
            texto = "En la junta extraordinaria se aprobó la derrama para reparar la fachada. " +
                "El importe se repartirá en tres cuotas a partir de enero."
        )
    }
    item { SeparadorFecha("Hoy") }
    item {
        AvisoOficialCard(
            titulo = "Corte de agua el martes de 9:00 a 13:00",
            fecha = "Martes, 15 de diciembre",
            texto = "Por obras de la compañía suministradora no habrá agua en todo el edificio " +
                "durante esa franja. Disculpad las molestias."
        )
    }
}

// ---------- Cabecera ----------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ConversacionTopBar(
    canal: CanalChat,
    subtitulo: String,
    onVolver: () -> Unit
) {
    Column {
        TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(containerColor = ComunifyCard),
            navigationIcon = {
                IconButton(onClick = onVolver) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Volver a chats",
                        tint = ComunifyNavy
                    )
                }
            },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CanalAvatar(canal, tamano = 36)
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text(
                            text = canal.titulo,
                            style = MaterialTheme.typography.titleSmall,
                            color = ComunifyNavy
                        )
                        Text(
                            text = subtitulo,
                            style = MaterialTheme.typography.bodySmall,
                            color = ComunifyTextSecondary
                        )
                    }
                }
            }
        )
        HorizontalDivider(thickness = 1.dp, color = ComunifyBorder)
    }
}

// ---------- Barra inferior para escribir ----------

@Composable
private fun BarraEscribir() {
    var texto by rememberSaveable { mutableStateOf("") }

    Surface(color = ComunifyCard) {
        Column {
            HorizontalDivider(thickness = 1.dp, color = ComunifyBorder)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .imePadding()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = texto,
                    onValueChange = { texto = it },
                    placeholder = { Text("Escribe un mensaje...") },
                    shape = RoundedCornerShape(24.dp),
                    maxLines = 4,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = ComunifyCream,
                        unfocusedContainerColor = ComunifyCream,
                        focusedBorderColor = ComunifyTeal,
                        unfocusedBorderColor = ComunifyBorderStrong,
                        unfocusedPlaceholderColor = ComunifyTextSecondary
                    ),
                    modifier = Modifier.weight(1f)
                )
                Spacer(Modifier.width(8.dp))
                FilledIconButton(
                    onClick = { texto = "" },
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = ComunifyTeal,
                        contentColor = OnPrimary
                    ),
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.Send,
                        contentDescription = "Enviar"
                    )
                }
            }
        }
    }
}

// ---------- Variante del canal Avisos: sin campo de texto ----------

@Composable
private fun AvisoSoloLectura() {
    Surface(color = ComunifyWell) {
        Column {
            HorizontalDivider(thickness = 1.dp, color = ComunifyBorder)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Lock,
                    contentDescription = null,
                    tint = ComunifyTextSecondary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "Solo el administrador puede publicar en este canal",
                    style = MaterialTheme.typography.bodySmall,
                    color = ComunifyTextSecondary,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

// ---------- Previews ----------

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ConversacionBloquePreview() {
    ComunifyTheme {
        ConversacionScreen(canal = CanalChat.BLOQUE)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ConversacionAvisosPreview() {
    ComunifyTheme {
        ConversacionScreen(canal = CanalChat.AVISOS)
    }
}
