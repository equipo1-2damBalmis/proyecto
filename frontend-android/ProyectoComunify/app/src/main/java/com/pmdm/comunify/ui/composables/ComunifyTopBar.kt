package com.pmdm.comunify.ui.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.pmdm.comunify.R
import com.pmdm.comunify.ui.theme.ComunifyCard
import com.pmdm.comunify.ui.theme.ComunifyNavy

// Barra superior de las pantallas de acceso (Inicio de sesión y Registro):
// logo y nombre de la app a la izquierda y botón de volver a la derecha.
// Stateless: el clic se eleva con onVolver.
@Composable
fun ComunifyTopBar(onVolver: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo de Comunify",
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = "Comunify",
            style = MaterialTheme.typography.titleMedium,
            color = ComunifyNavy
        )
        Spacer(Modifier.weight(1f))
        IconButton(
            onClick = onVolver,
            modifier = Modifier
                .size(40.dp)
                .shadow(1.dp, CircleShape)
                .background(ComunifyCard, CircleShape)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                contentDescription = "Volver atrás",
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
