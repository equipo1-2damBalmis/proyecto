package com.pmdm.comunify.ui.features.bienvenida

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.DonutLarge
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pmdm.comunify.ui.theme.Ambar
import com.pmdm.comunify.ui.theme.AzulMarino
import com.pmdm.comunify.ui.theme.ComunifyTheme
import com.pmdm.comunify.ui.theme.Coral
import com.pmdm.comunify.ui.theme.Turquesa
import com.pmdm.comunify.ui.theme.Verde

@Composable
fun BienvenidaScreen(
    onAccederClick: () -> Unit,
    onRegistrarseClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        EtiquetaPortal()
        Spacer(Modifier.height(20.dp))
        Logo()
        Spacer(Modifier.height(20.dp))
        Cabecera()
        Spacer(Modifier.height(24.dp))
        Ventajas()
        Spacer(Modifier.height(20.dp))
        Acciones(
            onAccederClick = onAccederClick,
            onRegistrarseClick = onRegistrarseClick
        )
        Spacer(Modifier.height(20.dp))
        ComunidadesAdheridas()
        Spacer(Modifier.height(20.dp))
        PieLegal()
    }
}

// "Tu edificio al día • Portal Oficial"
@Composable
private fun EtiquetaPortal() {
    Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(Verde, CircleShape)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "Tu edificio al día • Portal Oficial",
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun Logo() {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        shadowElevation = 6.dp
    ) {
        Box(
            modifier = Modifier
                .padding(10.dp)
                .size(80.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(AzulMarino),
            contentAlignment = Alignment.Center
        ) {
            // Provisional: cambiar por el logo real, guardado en res/drawable:
            // Image(painterResource(R.drawable.logo_comunify), "Logo de Comunify")
            Icon(
                imageVector = Icons.Filled.Apartment,
                contentDescription = "Logo de Comunify",
                tint = Color.White,
                modifier = Modifier.size(48.dp)
            )
        }
    }
}

@Composable
private fun Cabecera() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Bienvenido a\nComunify",
            fontSize = 30.sp,
            lineHeight = 36.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Gestión de propietarios y convivencia",
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text = "Gestiona gastos, consulta recibos y mantén una convivencia ágil " +
                "con tus vecinos y administrador.",
            fontSize = 14.sp,
            lineHeight = 21.sp,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 12.dp)
        )
    }
}

@Composable
private fun Ventajas() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        TarjetaVentaja(
            icono = Icons.Filled.DonutLarge,
            color = Turquesa,
            titulo = "Cuentas",
            descripcion = "100% claras",
            modifier = Modifier.weight(1f)
        )
        TarjetaVentaja(
            icono = Icons.Filled.Receipt,
            color = Ambar,
            titulo = "Recibos",
            descripcion = "Pagos directos",
            modifier = Modifier.weight(1f)
        )
        TarjetaVentaja(
            icono = Icons.Filled.Forum,
            color = Coral,
            titulo = "Vecindario",
            descripcion = "Votos y avisos",
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun TarjetaVentaja(
    icono: ImageVector,
    color: Color,
    titulo: String,
    descripcion: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 1.dp
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .background(color.copy(alpha = 0.18f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icono,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = titulo,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = descripcion,
                fontSize = 11.sp,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun Acciones(
    onAccederClick: () -> Unit,
    onRegistrarseClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            BotonConIcono(
                texto = "Acceder",
                icono = Icons.Filled.Lock,
                colorFondo = MaterialTheme.colorScheme.primary,
                colorTexto = MaterialTheme.colorScheme.onPrimary,
                onClick = onAccederClick
            )
            BotonConIcono(
                texto = "¡Soy nuevo! Regístrate",
                icono = Icons.Filled.PersonAdd,
                colorFondo = MaterialTheme.colorScheme.surfaceVariant,
                colorTexto = MaterialTheme.colorScheme.onSurface,
                onClick = onRegistrarseClick
            )
        }
    }
}

@Composable
private fun BotonConIcono(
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
            .height(50.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colorFondo,
            contentColor = colorTexto
        ),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        Icon(
            imageVector = icono,
            contentDescription = null,
            modifier = Modifier.size(18.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text(text = texto, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun ComunidadesAdheridas() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(
                        MaterialTheme.colorScheme.surfaceVariant,
                        RoundedCornerShape(10.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Apartment,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Comunidades adheridas",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "+3.400 fincas y propietarios activos",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.width(8.dp))
            // Espaciado negativo para que los círculos se solapen
            Row(horizontalArrangement = Arrangement.spacedBy((-8).dp)) {
                listOf(Turquesa, Ambar, Coral).forEach { color ->
                    Box(
                        modifier = Modifier
                            .size(26.dp)
                            .background(color, CircleShape)
                            .border(2.dp, MaterialTheme.colorScheme.surface, CircleShape)
                    )
                }
            }
        }
    }
}

@Composable
private fun PieLegal() {
    Text(
        text = "Privacidad RGPD  •  Seguridad SSL 256-bit  •  Ayuda Vecinal",
        fontSize = 11.sp,
        textAlign = TextAlign.Center,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.fillMaxWidth()
    )
}

@Preview(name = "Claro", showBackground = true, widthDp = 390, heightDp = 844)
@Preview(
    name = "Oscuro",
    showBackground = true,
    widthDp = 390,
    heightDp = 844,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun BienvenidaScreenPreview() {
    ComunifyTheme {
        BienvenidaScreen(onAccederClick = {}, onRegistrarseClick = {})
    }
}
