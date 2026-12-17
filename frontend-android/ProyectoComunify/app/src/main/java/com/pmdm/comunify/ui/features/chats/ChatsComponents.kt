package com.pmdm.comunify.ui.features.chats

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Apartment
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pmdm.comunify.ui.theme.ChipInfoBorde
import com.pmdm.comunify.ui.theme.ChipInfoFondo
import com.pmdm.comunify.ui.theme.ChipInfoTexto
import com.pmdm.comunify.ui.theme.ChipVencidoBorde
import com.pmdm.comunify.ui.theme.ChipVencidoFondo
import com.pmdm.comunify.ui.theme.ChipVencidoTexto
import com.pmdm.comunify.ui.theme.ComunifyBorder
import com.pmdm.comunify.ui.theme.ComunifyCard
import com.pmdm.comunify.ui.theme.ComunifyCoral
import com.pmdm.comunify.ui.theme.ComunifyNavy
import com.pmdm.comunify.ui.theme.ComunifySuccess
import com.pmdm.comunify.ui.theme.ComunifyTeal
import com.pmdm.comunify.ui.theme.ComunifyTextSecondary
import com.pmdm.comunify.ui.theme.OnPrimary

// Los 4 canales fijos, en el orden del boceto.
// Sprint 3: solo sirve para saber qué conversación se abre (no es un modelo de datos).
enum class CanalChat(val titulo: String) {
    PRESIDENTE("Presidente"),
    BLOQUE("Bloque B (Portal 2)"),
    COMUNIDAD("Comunidad General"),
    AVISOS("Avisos Oficiales")
}

// Pestañas de la barra inferior (Inicio · Chats · Historial de gastos)
enum class ChatsTab(val label: String, val icono: ImageVector) {
    INICIO("Inicio", Icons.Outlined.Home),
    CHATS("Chats", Icons.Outlined.ChatBubbleOutline),
    HISTORIAL("Historial", Icons.Outlined.ReceiptLong)
}

// Icono y color del avatar de cada canal
private fun CanalChat.icono(): ImageVector = when (this) {
    CanalChat.PRESIDENTE -> Icons.Rounded.Person
    CanalChat.BLOQUE -> Icons.Outlined.Apartment
    CanalChat.COMUNIDAD -> Icons.Outlined.Groups
    CanalChat.AVISOS -> Icons.Outlined.Campaign
}

private fun CanalChat.color(): Color = when (this) {
    CanalChat.PRESIDENTE -> ComunifyTeal
    CanalChat.BLOQUE -> ComunifyNavy
    CanalChat.COMUNIDAD -> ComunifySuccess
    CanalChat.AVISOS -> ComunifyCoral
}

// ---------- Avatar circular del canal ----------

@Composable
fun CanalAvatar(canal: CanalChat, tamano: Int = 48) {
    Box(
        modifier = Modifier
            .size(tamano.dp)
            .clip(CircleShape)
            .background(canal.color().copy(alpha = 0.12f)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = canal.icono(),
            contentDescription = canal.titulo,
            tint = canal.color(),
            modifier = Modifier.size((tamano / 2).dp)
        )
    }
}

// ---------- Fila de un canal en la lista ----------

@Composable
fun CanalItem(
    canal: CanalChat,
    autor: String,
    ultimoMensaje: String,
    hora: String,
    noLeidos: Int,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = ComunifyCard,
        border = BorderStroke(1.dp, ComunifyBorder),
        shadowElevation = 1.dp,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CanalAvatar(canal)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = canal.titulo,
                        style = MaterialTheme.typography.titleSmall,
                        color = ComunifyNavy,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    if (canal == CanalChat.AVISOS) {
                        Spacer(Modifier.width(6.dp))
                        EtiquetaChip(
                            texto = "OFICIAL",
                            fondo = ChipVencidoFondo,
                            textoColor = ChipVencidoTexto,
                            borde = ChipVencidoBorde
                        )
                    }
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "$autor: $ultimoMensaje",
                    style = MaterialTheme.typography.bodySmall,
                    color = ComunifyTextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(Modifier.width(8.dp))
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = hora,
                    style = MaterialTheme.typography.labelMedium,
                    color = if (noLeidos > 0) ComunifyTeal else ComunifyTextSecondary
                )
                Spacer(Modifier.height(6.dp))
                if (noLeidos > 0) {
                    Box(
                        modifier = Modifier
                            .size(22.dp)
                            .clip(CircleShape)
                            .background(ComunifyCoral),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = noLeidos.toString(),
                            style = MaterialTheme.typography.labelSmall,
                            color = OnPrimary
                        )
                    }
                } else {
                    Spacer(Modifier.height(22.dp))
                }
            }
        }
    }
}

// ---------- Chip pequeño (OFICIAL, fechas...) ----------

@Composable
fun EtiquetaChip(
    texto: String,
    fondo: Color = ChipInfoFondo,
    textoColor: Color = ChipInfoTexto,
    borde: Color = ChipInfoBorde
) {
    Surface(
        shape = CircleShape,
        color = fondo,
        border = BorderStroke(1.dp, borde)
    ) {
        Text(
            text = texto,
            style = MaterialTheme.typography.labelSmall,
            color = textoColor,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )
    }
}

// ---------- Separador de fecha en la conversación ----------

@Composable
fun SeparadorFecha(texto: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        EtiquetaChip(texto = texto)
    }
}

// ---------- Burbujas de mensaje ----------

@Composable
fun MensajePropio(texto: String, hora: String) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.End
    ) {
        Surface(
            shape = RoundedCornerShape(16.dp, 16.dp, 4.dp, 16.dp),
            color = ComunifyTeal,
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                Text(
                    text = texto,
                    style = MaterialTheme.typography.bodyMedium,
                    color = OnPrimary
                )
                Text(
                    text = hora,
                    style = MaterialTheme.typography.labelSmall,
                    color = OnPrimary.copy(alpha = 0.8f),
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}

@Composable
fun MensajeOtro(autor: String, texto: String, hora: String) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start
    ) {
        Surface(
            shape = RoundedCornerShape(16.dp, 16.dp, 16.dp, 4.dp),
            color = ComunifyCard,
            border = BorderStroke(1.dp, ComunifyBorder),
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                Text(
                    text = autor,
                    style = MaterialTheme.typography.labelMedium,
                    color = ComunifyTeal
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = texto,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ComunifyNavy
                )
                Text(
                    text = hora,
                    style = MaterialTheme.typography.labelSmall,
                    color = ComunifyTextSecondary,
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}

// ---------- Tarjeta de un aviso oficial ----------

@Composable
fun AvisoOficialCard(titulo: String, fecha: String, texto: String) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = ComunifyCard,
        border = BorderStroke(1.dp, ComunifyBorder),
        shadowElevation = 1.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            CanalAvatar(CanalChat.AVISOS, tamano = 40)
            Spacer(Modifier.width(12.dp))
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = titulo,
                    style = MaterialTheme.typography.titleSmall,
                    color = ComunifyNavy
                )
                Text(
                    text = fecha,
                    style = MaterialTheme.typography.labelMedium,
                    color = ComunifyTextSecondary
                )
                Text(
                    text = texto,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ComunifyNavy
                )
            }
        }
    }
}

// ---------- Barra de navegación inferior ----------

@Composable
fun ChatsBottomBar(
    tabSeleccionada: ChatsTab = ChatsTab.CHATS,
    onTabSelected: (ChatsTab) -> Unit = {}
) {
    Column {
        HorizontalDivider(thickness = 1.dp, color = ComunifyBorder)
        NavigationBar(
            containerColor = ComunifyCard,
            tonalElevation = 0.dp
        ) {
            ChatsTab.entries.forEach { tab ->
                NavigationBarItem(
                    selected = tab == tabSeleccionada,
                    onClick = { onTabSelected(tab) },
                    icon = { Icon(imageVector = tab.icono, contentDescription = tab.label) },
                    label = {
                        Text(
                            text = tab.label,
                            style = MaterialTheme.typography.labelMedium.copy(fontSize = 11.sp)
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = ComunifyTeal,
                        selectedTextColor = ComunifyTeal,
                        indicatorColor = ComunifyTeal.copy(alpha = 0.12f),
                        unselectedIconColor = ComunifyTextSecondary,
                        unselectedTextColor = ComunifyTextSecondary
                    )
                )
            }
        }
    }
}
