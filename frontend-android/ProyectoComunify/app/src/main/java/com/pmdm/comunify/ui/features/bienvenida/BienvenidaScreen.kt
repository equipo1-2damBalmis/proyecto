package com.pmdm.comunify.ui.features.bienvenida

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.outlined.Apartment
import androidx.compose.material.icons.outlined.LockOpen
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pmdm.comunify.R
import com.pmdm.comunify.ui.theme.ChipPendienteTexto
import com.pmdm.comunify.ui.theme.ComunifyCard
import com.pmdm.comunify.ui.theme.ComunifyCoral
import com.pmdm.comunify.ui.theme.ComunifyCream
import com.pmdm.comunify.ui.theme.ComunifyHoney
import com.pmdm.comunify.ui.theme.ComunifyNavy
import com.pmdm.comunify.ui.theme.ComunifySuccess
import com.pmdm.comunify.ui.theme.ComunifyTeal
import com.pmdm.comunify.ui.theme.ComunifyTheme
import com.pmdm.comunify.ui.theme.OnPrimary

// Pantalla de acceso y bienvenida. Sprint 3: solo la parte visual.
@Composable
fun BienvenidaScreen(
    onAccederClick: () -> Unit = {},
    onRegistrarseClick: () -> Unit = {}
) {
    Scaffold(containerColor = ComunifyCream) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            EtiquetaPortal()
            Spacer(Modifier.height(16.dp))
            LogoComunify()
            Spacer(Modifier.height(14.dp))
            TextosBienvenida()
            Spacer(Modifier.height(20.dp))
            Ventajas()
            Spacer(Modifier.height(20.dp))
            BotonesAcceso(
                onAccederClick = onAccederClick,
                onRegistrarseClick = onRegistrarseClick
            )
            Spacer(Modifier.height(24.dp))
            ComunidadesAdheridas()
            Spacer(Modifier.height(24.dp))
            PieLegal()
        }
    }
}

@Composable
private fun EtiquetaPortal() {
    Surface(
        shape = CircleShape,
        color = ComunifyCard,
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(ComunifySuccess, CircleShape)
            )
            Text(
                text = "Tu edificio al día • Portal Oficial",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun LogoComunify() {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = ComunifyCard,
        shadowElevation = 4.dp
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo de Comunify",
            modifier = Modifier
                .padding(10.dp)
                .size(80.dp)
                .clip(RoundedCornerShape(16.dp))
        )
    }
}

@Composable
private fun TextosBienvenida() {
    Text(
        text = "Bienvenido a\nComunify",
        style = MaterialTheme.typography.headlineLarge,
        color = ComunifyNavy,
        textAlign = TextAlign.Center
    )
    Spacer(Modifier.height(4.dp))
    Text(
        text = "Gestión de propietarios y convivencia",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.secondary,
        textAlign = TextAlign.Center
    )
    Spacer(Modifier.height(12.dp))
    Text(
        text = "Gestiona gastos, consulta recibos y mantén una convivencia ágil " +
            "con tus vecinos y administrador.",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center,
        modifier = Modifier.widthIn(max = 320.dp)
    )
}

@Composable
private fun Ventajas() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        TarjetaVentaja(
            icono = Icons.Filled.PieChart,
            colorIcono = ComunifyTeal,
            colorFondo = ComunifyTeal.copy(alpha = 0.10f),
            titulo = "Cuentas",
            descripcion = "100% claras",
            modifier = Modifier.weight(1f)
        )
        TarjetaVentaja(
            icono = Icons.Filled.AccountBalanceWallet,
            colorIcono = ChipPendienteTexto,
            colorFondo = ComunifyHoney.copy(alpha = 0.20f),
            titulo = "Recibos",
            descripcion = "Pagos directos",
            modifier = Modifier.weight(1f)
        )
        TarjetaVentaja(
            icono = Icons.Filled.Forum,
            colorIcono = ComunifyCoral,
            colorFondo = ComunifyCoral.copy(alpha = 0.15f),
            titulo = "Vecindario",
            descripcion = "Votos y avisos",
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun TarjetaVentaja(
    icono: ImageVector,
    colorIcono: Color,
    colorFondo: Color,
    titulo: String,
    descripcion: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = ComunifyCard,
        shadowElevation = 1.dp
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(colorFondo, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icono,
                    contentDescription = null,
                    tint = colorIcono,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = titulo,
                style = MaterialTheme.typography.labelMedium,
                color = ComunifyNavy,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = descripcion,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun BotonesAcceso(
    onAccederClick: () -> Unit,
    onRegistrarseClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = ComunifyCard,
        shadowElevation = 3.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            BotonAcceso(
                texto = "Acceder",
                icono = Icons.Outlined.LockOpen,
                colorFondo = ComunifyTeal,
                colorTexto = OnPrimary,
                onClick = onAccederClick
            )
            BotonAcceso(
                texto = "¡Soy nuevo! Regístrate",
                icono = Icons.Outlined.PersonAdd,
                colorFondo = ComunifyCream,
                colorTexto = ComunifyNavy,
                onClick = onRegistrarseClick
            )
        }
    }
}

@Composable
private fun BotonAcceso(
    texto: String,
    icono: ImageVector,
    colorFondo: Color,
    colorTexto: Color,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colorFondo,
            contentColor = colorTexto
        )
    ) {
        Icon(
            imageVector = icono,
            contentDescription = null,
            modifier = Modifier.size(20.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text(text = texto, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
private fun ComunidadesAdheridas() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = ComunifyCard.copy(alpha = 0.8f)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(
                        MaterialTheme.colorScheme.surfaceContainer,
                        RoundedCornerShape(8.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Apartment,
                    contentDescription = null,
                    tint = ComunifyNavy,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Comunidades adheridas",
                    style = MaterialTheme.typography.labelMedium,
                    color = ComunifyNavy
                )
                Text(
                    text = "+3.400 fincas y propietarios activos",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.width(8.dp))
            // Espaciado negativo para que los círculos se solapen
            Row(horizontalArrangement = Arrangement.spacedBy((-6).dp)) {
                CirculoInfo(color = ComunifyTeal) {
                    Text(
                        text = "ES",
                        style = MaterialTheme.typography.labelSmall,
                        color = OnPrimary
                    )
                }
                CirculoInfo(color = ComunifyHoney) {
                    Text(
                        text = "24h",
                        style = MaterialTheme.typography.labelSmall,
                        color = ComunifyNavy
                    )
                }
                CirculoInfo(color = ComunifyCoral) {
                    Icon(
                        imageVector = Icons.Filled.Lock,
                        contentDescription = null,
                        tint = OnPrimary,
                        modifier = Modifier.size(12.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun CirculoInfo(
    color: Color,
    contenido: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .size(24.dp)
            .background(color, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        contenido()
    }
}

@Composable
private fun PieLegal() {
    Text(
        text = "Privacidad RGPD   •   Seguridad SSL 256-bit   •   Ayuda Vecinal",
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.outline,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun BienvenidaScreenPreview() {
    ComunifyTheme {
        BienvenidaScreen()
    }
}
