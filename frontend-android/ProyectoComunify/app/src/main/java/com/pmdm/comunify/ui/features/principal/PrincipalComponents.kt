package com.pmdm.comunify.ui.features.principal

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Apartment
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.SupportAgent
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pmdm.comunify.R
import com.pmdm.comunify.models.MetodoPago
import com.pmdm.comunify.ui.theme.*
import java.math.BigDecimal

// ---------- 1. Barra Superior ----------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrincipalTopBar(
    titulo: String,
    onPerfilClick: () -> Unit
) {
    Column {
        CenterAlignedTopAppBar(
            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = ComunifyCream,
                titleContentColor = ComunifyNavy
            ),
            navigationIcon = {
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Logotipo Comunify",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .padding(start = 16.dp)
                        .size(36.dp)
                        .clip(RoundedCornerShape(10.dp))
                )
            },
            title = {
                Text(
                    text = titulo,
                    style = MaterialTheme.typography.titleLarge,
                    color = ComunifyNavy
                )
            },
            actions = {
                IconButton(
                    onClick = onPerfilClick,
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(ComunifyTeal),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Person,
                            contentDescription = "Perfil de usuario",
                            tint = OnPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        )
        HorizontalDivider(thickness = 1.dp, color = ComunifyBorder)
    }
}

// ---------- 2. Card de Saludo y Comunidad ----------

@Composable
fun SaludoComunidadCard(
    nombreUsuario: String,
    ubicacion: String,
    totalVecinos: Int,
    presidencia: String
) {
    ComunifyCard {
        Text(
            text = "¡Hola, $nombreUsuario! \uD83D\uDC4B",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = ComunifyTextPrimary
        )
        Spacer(modifier = Modifier.height(6.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Outlined.Apartment,
                contentDescription = null,
                tint = ComunifyTeal,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = ubicacion,
                style = MaterialTheme.typography.bodySmall,
                color = ComunifyTextSecondary
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        HorizontalDivider(thickness = 1.dp, color = ComunifyWell)
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(ComunifySuccess)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "COMUNIDAD ACTIVA • $totalVecinos VECINOS",
                    style = MaterialTheme.typography.labelSmall,
                    color = ComunifyTextPrimary
                )
            }
            Text(
                text = "Presidencia: $presidencia",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = ComunifyTextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

// ---------- 3. Card de Cuota Pendiente / Vencida / Al Corriente ----------

@Composable
fun CuotaPendienteCard(
    cuota: CuotaPendienteUi,
    onPagarClick: () -> Unit,
    onVerDesgloseClick: () -> Unit
) {
    val textoSaldoTrasPago = if (cuota.saldoTrasPago.signum() == 0) {
        "${formatEuros(BigDecimal.ZERO)} (Al corriente)"
    } else {
        "${formatEuros(cuota.saldoTrasPago)} pendientes"
    }

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = ComunifyCard,
        border = BorderStroke(1.dp, ComunifyBorder),
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(ComunifyCoral, ComunifyNavy)
                        )
                    )
            )

            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(ChipVencidoFondo)
                            .border(1.dp, ChipVencidoBorde, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (cuota.estaVencida) Icons.Rounded.ErrorOutline else Icons.Rounded.WaterDrop,
                            contentDescription = "Estado del recibo",
                            tint = ChipVencidoTexto,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            StatusChip(
                                texto = if (cuota.estaVencida) "RECIBO VENCIDO" else "RECIBO PENDIENTE",
                                bgColor = ChipVencidoFondo,
                                textColor = ChipVencidoTexto,
                                borderColor = ChipVencidoBorde
                            )
                            StatusChip(
                                texto = cuota.etiquetaPlazo,
                                bgColor = if (cuota.estaVencida) ChipVencidoFondo else ChipPendienteFondo,
                                textColor = if (cuota.estaVencida) ChipVencidoTexto else ChipPendienteTexto,
                                borderColor = if (cuota.estaVencida) ChipVencidoBorde else ChipPendienteBorde
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = cuota.titulo,
                            style = MaterialTheme.typography.titleMedium,
                            color = ComunifyTextPrimary
                        )
                        Text(
                            text = formatEuros(cuota.importe),
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Bold,
                                fontFeatureSettings = "tnum"
                            ),
                            color = ChipVencidoTexto
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = cuota.descripcionPeriodo,
                            style = MaterialTheme.typography.bodySmall,
                            color = ComunifyTextSecondary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(ComunifyCream)
                        .border(1.dp, ComunifyBorder, RoundedCornerShape(8.dp))
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Estado tras pago:",
                        style = MaterialTheme.typography.bodySmall,
                        color = ComunifyTextSecondary
                    )
                    Text(
                        text = textoSaldoTrasPago,
                        style = MaterialTheme.typography.labelMedium.copy(fontFeatureSettings = "tnum"),
                        color = if (cuota.saldoTrasPago.signum() == 0) ComunifySuccess else ChipPendienteTexto
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = onPagarClick,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ComunifyTeal,
                        contentColor = OnPrimary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CreditCard,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Pagar ${formatEuros(cuota.importe)} ahora",
                        style = MaterialTheme.typography.labelLarge.copy(fontFeatureSettings = "tnum")
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedButton(
                    onClick = onVerDesgloseClick,
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, ComunifyBorder),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = ComunifyWell,
                        contentColor = ComunifyNavy
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Description,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Ver desglose",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Composable
fun EstadoAlCorrienteCard() {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = ChipPagadoFondo,
        border = BorderStroke(1.dp, ChipPagadoBorde),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = "Al corriente de pago",
                tint = ComunifySuccess,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = "Estás al corriente de pago",
                    style = MaterialTheme.typography.titleMedium,
                    color = ComunifyTextPrimary
                )
                Text(
                    text = "No tienes cuotas ni recibos pendientes este mes.",
                    style = MaterialTheme.typography.bodySmall,
                    color = ComunifyTextSecondary
                )
            }
        }
    }
}

// ---------- 4. Card de Gráfica Circular (Donut) de Gastos ----------

@Composable
fun GastosDonutCard(
    etiquetaPeriodo: String,
    totalPorVecino: BigDecimal,
    categorias: List<CategoriaGastoUi>
) {
    ComunifyCard {
        Text(
            text = "Gastos",
            style = MaterialTheme.typography.titleMedium,
            color = ComunifyTextPrimary
        )
        Text(
            text = "Transparencia contable en tiempo real",
            style = MaterialTheme.typography.bodySmall,
            color = ComunifyTextSecondary
        )

        Spacer(modifier = Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp),
            contentAlignment = Alignment.Center
        ) {
            DonutChart(
                categorias = categorias,
                modifier = Modifier.size(176.dp)
            )
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = etiquetaPeriodo,
                    style = MaterialTheme.typography.labelSmall,
                    color = ComunifyTextSecondary
                )
                Text(
                    text = formatEuros(totalPorVecino),
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontFeatureSettings = "tnum"
                    ),
                    color = ComunifyTextPrimary
                )
                Text(
                    text = "Por vecino",
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                    color = ComunifyTextSecondary
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        val filas = categorias.chunked(2)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            filas.forEach { fila ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    fila.forEach { cat ->
                        LeyendaCategoriaWell(
                            categoria = cat,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (fila.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun DonutChart(
    categorias: List<CategoriaGastoUi>,
    modifier: Modifier = Modifier
) {
    val total = categorias.sumOf { it.importe.toDouble() }.coerceAtLeast(0.01)

    Canvas(modifier = modifier) {
        val strokeWidth = 22.dp.toPx()
        val diameter = size.minDimension - strokeWidth
        val topLeft = Offset(strokeWidth / 2f, strokeWidth / 2f)
        val arcSize = Size(diameter, diameter)

        var startAngle = -90f
        categorias.forEach { cat ->
            val sweepAngle = ((cat.importe.toDouble() / total) * 360.0).toFloat()
            drawArc(
                color = cat.color,
                startAngle = startAngle,
                sweepAngle = sweepAngle,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
            )
            startAngle += sweepAngle
        }
    }
}

@Composable
private fun LeyendaCategoriaWell(
    categoria: CategoriaGastoUi,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(ComunifyCream)
            .border(1.dp, ComunifyBorder, RoundedCornerShape(8.dp))
            .padding(horizontal = 10.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(categoria.color)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(
                text = categoria.nombre,
                style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                color = ComunifyTextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = formatEuros(categoria.importe),
                style = MaterialTheme.typography.labelMedium.copy(fontFeatureSettings = "tnum"),
                color = ComunifyTextPrimary
            )
        }
    }
}

// ---------- 5. Tablón de la Comunidad (Avisos y Alertas) ----------

@Composable
fun TablonHeader(
    nuevosCount: Int,
    totalCount: Int,
    mostrandoTodos: Boolean,
    onToggleVerTodos: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Tablón de la\nComunidad",
                style = MaterialTheme.typography.titleMedium,
                color = ComunifyTextPrimary
            )
            Spacer(modifier = Modifier.width(10.dp))
            StatusChip(
                texto = "$nuevosCount nuevos",
                bgColor = ChipInfoFondo,
                textColor = ChipInfoTexto,
                borderColor = ChipInfoBorde
            )
        }

        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .clickable(onClick = onToggleVerTodos)
                .padding(horizontal = 6.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (mostrandoTodos) "Ver menos" else "Ver todos ($totalCount)",
                style = MaterialTheme.typography.labelMedium,
                color = ComunifyTeal
            )
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = null,
                tint = ComunifyTeal,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun AvisoCard(
    aviso: AvisoUi,
    onClick: () -> Unit
) {
    val estilo = when (aviso.tipo) {
        TipoAvisoUi.URGENTE -> QuadEstilo(
            ChipVencidoFondo,
            ChipVencidoTexto,
            ChipVencidoBorde,
            Icons.Rounded.ErrorOutline
        )
        TipoAvisoUi.RECORDATORIO -> QuadEstilo(
            ChipPendienteFondo,
            ChipPendienteTexto,
            ChipPendienteBorde,
            Icons.Outlined.NotificationsActive
        )
        TipoAvisoUi.COMUNICADO -> QuadEstilo(
            SecondaryContainer.copy(alpha = 0.45f),
            OnSecondaryContainer,
            SecondaryContainer,
            Icons.Outlined.CalendarToday
        )
        TipoAvisoUi.AVISO -> QuadEstilo(
            ChipPagadoFondo,
            ChipPagadoTexto,
            ChipPagadoBorde,
            Icons.Rounded.CheckCircle
        )
    }

    ComunifyCard(onClick = onClick) {
        Row(verticalAlignment = Alignment.Top) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(estilo.bg)
                    .border(1.dp, estilo.border, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = estilo.icon,
                    contentDescription = aviso.tipo.etiqueta,
                    tint = estilo.text,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StatusChip(
                        texto = aviso.tipo.etiqueta,
                        bgColor = estilo.bg,
                        textColor = estilo.text,
                        borderColor = estilo.border
                    )
                    Text(
                        text = aviso.fechaRelativa,
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                        color = ComunifyTextSecondary
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = aviso.titulo,
                    style = MaterialTheme.typography.titleSmall,
                    color = ComunifyTextPrimary
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = aviso.descripcion,
                    style = MaterialTheme.typography.bodySmall,
                    color = ComunifyTextSecondary
                )

                if (aviso.accionSecundaria != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = aviso.accionSecundaria,
                        style = MaterialTheme.typography.labelMedium,
                        color = ComunifyTeal
                    )
                }
            }
        }
    }
}

private data class QuadEstilo(
    val bg: Color,
    val text: Color,
    val border: Color,
    val icon: ImageVector
)

// ---------- 6. Card de Contacto (Administración / Conserje) ----------

@Composable
fun ConserjeCard(
    conserje: ConserjeUi,
    onLlamarClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = ComunifyWell,
        border = BorderStroke(1.dp, ComunifyBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(ComunifyCard)
                    .border(1.dp, ComunifyBorder, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.SupportAgent,
                    contentDescription = null,
                    tint = ComunifyNavy,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${conserje.etiquetaRol}: ${conserje.nombre}",
                    style = MaterialTheme.typography.titleSmall,
                    color = ComunifyTextPrimary
                )
                Text(
                    text = conserje.horario,
                    style = MaterialTheme.typography.bodySmall,
                    color = ComunifyTextSecondary
                )
            }

            IconButton(
                onClick = onLlamarClick,
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(ComunifyCard)
                    .border(1.dp, ComunifyBorder, CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Phone,
                    contentDescription = "Llamar",
                    tint = ComunifyTeal,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

// ---------- 7. Barra de Navegación Inferior (Footer) ----------

@Composable
fun PrincipalBottomBar(
    tabSeleccionada: PrincipalTab,
    mensajesSinLeer: Int,
    onTabSelected: (PrincipalTab) -> Unit
) {
    Column {
        HorizontalDivider(thickness = 1.dp, color = ComunifyBorder)
        NavigationBar(
            containerColor = ComunifyCard,
            tonalElevation = 0.dp
        ) {
            PrincipalTab.entries.forEach { tab ->
                val seleccionada = tab == tabSeleccionada
                val icono = when (tab) {
                    PrincipalTab.INICIO -> Icons.Outlined.Home
                    PrincipalTab.CHATS -> Icons.Outlined.ChatBubbleOutline
                    PrincipalTab.HISTORIAL -> Icons.Outlined.ReceiptLong
                    PrincipalTab.COMUNIDAD -> Icons.Outlined.Campaign
                }

                NavigationBarItem(
                    selected = seleccionada,
                    onClick = { onTabSelected(tab) },
                    icon = {
                        if (tab == PrincipalTab.CHATS && mensajesSinLeer > 0) {
                            BadgedBox(
                                badge = {
                                    Badge(
                                        containerColor = ComunifyCoral,
                                        contentColor = OnPrimary
                                    ) {
                                        Text(
                                            text = mensajesSinLeer.toString(),
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    }
                                }
                            ) {
                                Icon(imageVector = icono, contentDescription = tab.label)
                            }
                        } else {
                            Icon(imageVector = icono, contentDescription = tab.label)
                        }
                    },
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

// ---------- 8. Diálogos de Pago y Desglose ----------

@Composable
fun DialogoConfirmarPago(
    cuota: CuotaPendienteUi,
    onDismiss: () -> Unit,
    onConfirmar: (MetodoPago) -> Unit
) {
    var metodoSeleccionado by remember { mutableStateOf(MetodoPago.TARJETA) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = ComunifyCard,
        shape = RoundedCornerShape(24.dp),
        title = {
            Text(
                text = "Confirmar pago",
                style = MaterialTheme.typography.titleMedium,
                color = ComunifyTextPrimary
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Vas a abonar ${formatEuros(cuota.importe)} correspondiente a:",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ComunifyTextSecondary
                )
                Text(
                    text = cuota.descripcionPeriodo,
                    style = MaterialTheme.typography.titleSmall,
                    color = ComunifyTextPrimary
                )
                Text(
                    text = "Método de pago:",
                    style = MaterialTheme.typography.labelMedium,
                    color = ComunifyTextPrimary
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MetodoPago.entries.forEach { metodo ->
                        FilterChip(
                            selected = metodoSeleccionado == metodo,
                            onClick = { metodoSeleccionado = metodo },
                            label = { Text(metodo.nombreVisible, style = MaterialTheme.typography.labelMedium) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ComunifyTeal,
                                selectedLabelColor = OnPrimary
                            )
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirmar(metodoSeleccionado) },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ComunifyTeal,
                    contentColor = OnPrimary
                )
            ) {
                Text(
                    text = "Pagar ${formatEuros(cuota.importe)}",
                    style = MaterialTheme.typography.labelLarge.copy(fontFeatureSettings = "tnum")
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar", color = ComunifyTextSecondary)
            }
        }
    )
}

@Composable
fun DialogoDesgloseCuota(
    cuota: CuotaPendienteUi,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = ComunifyCard,
        shape = RoundedCornerShape(24.dp),
        title = {
            Text(
                text = "Desglose del recibo",
                style = MaterialTheme.typography.titleMedium,
                color = ComunifyTextPrimary
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = cuota.descripcionPeriodo,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ComunifyTextSecondary
                )
                HorizontalDivider(color = ComunifyBorder)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Importe a pagar",
                        style = MaterialTheme.typography.titleSmall,
                        color = ComunifyTextPrimary
                    )
                    Text(
                        text = formatEuros(cuota.importe),
                        style = MaterialTheme.typography.labelLarge.copy(fontFeatureSettings = "tnum"),
                        color = ChipVencidoTexto
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Estado del plazo",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ComunifyTextSecondary
                    )
                    Text(
                        text = cuota.etiquetaPlazo,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (cuota.estaVencida) ChipVencidoTexto else ChipPendienteTexto
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Cerrar", color = ComunifyTeal, style = MaterialTheme.typography.labelLarge)
            }
        }
    )
}

// ---------- Helpers reutilizables ----------

@Composable
fun ComunifyCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val cardModifier = modifier
        .fillMaxWidth()
        .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = ComunifyCard,
        border = BorderStroke(1.dp, ComunifyBorder),
        shadowElevation = 1.dp,
        modifier = cardModifier
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            content = content
        )
    }
}

@Composable
fun StatusChip(
    texto: String,
    bgColor: Color,
    textColor: Color,
    borderColor: Color
) {
    Surface(
        shape = CircleShape,
        color = bgColor,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Text(
            text = texto,
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

