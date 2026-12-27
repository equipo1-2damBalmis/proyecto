package com.pmdm.comunify.ui.features.historial

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.PictureAsPdf
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.pmdm.comunify.models.EstadoPago
import com.pmdm.comunify.models.Gasto
import com.pmdm.comunify.models.TipoGasto
import com.pmdm.comunify.ui.theme.*
import java.math.BigDecimal
import java.math.RoundingMode
import java.text.NumberFormat
import java.time.format.DateTimeFormatter
import java.util.Locale

private val formatoMoneda: NumberFormat =
    NumberFormat.getCurrencyInstance(Locale("es", "ES"))

private val formatoFecha: DateTimeFormatter =
    DateTimeFormatter.ofPattern("dd/MM/yyyy")

fun BigDecimal.aEuros(): String = formatoMoneda.format(this)

private val mesesCortos = listOf(
    1 to "Ene", 2 to "Feb", 3 to "Mar", 4 to "Abr",
    5 to "May", 6 to "Jun", 7 to "Jul", 8 to "Ago",
    9 to "Sep", 10 to "Oct", 11 to "Nov", 12 to "Dic"
)

private data class ChipEstilo(
    val fondo: Color,
    val texto: Color,
    val borde: Color,
    val etiqueta: String
)

private fun EstadoPago.estiloChip(): ChipEstilo = when (this) {
    EstadoPago.PAGADO -> ChipEstilo(ChipPagadoFondo, ChipPagadoTexto, ChipPagadoBorde, "Pagado")
    EstadoPago.PENDIENTE -> ChipEstilo(ChipPendienteFondo, ChipPendienteTexto, ChipPendienteBorde, "Pendiente")
    EstadoPago.VENCIDO -> ChipEstilo(ChipVencidoFondo, ChipVencidoTexto, ChipVencidoBorde, "Vencido")
}

@Composable
private fun TarjetaHistorialBase(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = ComunifyCard,
        border = BorderStroke(1.dp, ComunifyBorder),
        content = {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                content = content
            )
        }
    )
}

@Composable
fun SelectorVistaHistorial(
    vistaActiva: VistaHistorial,
    onSeleccionarVista: (VistaHistorial) -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = ComunifyWell,
        border = BorderStroke(1.dp, ComunifyBorder)
    ) {
        Row(modifier = Modifier.padding(4.dp)) {
            listOf(
                VistaHistorial.MIS_GASTOS to "Mis Gastos",
                VistaHistorial.COMUNIDAD to "Comunidad"
            ).forEach { (vista, etiqueta) ->
                val seleccionado = vista == vistaActiva
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (seleccionado) ComunifyCard else Color.Transparent)
                        .clickable { onSeleccionarVista(vista) }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = etiqueta,
                        style = typography.labelLarge,
                        color = if (seleccionado) scheme.primary else ComunifyTextSecondary
                    )
                }
            }
        }
    }
}

@Composable
fun CarruselMeses(
    mesSeleccionado: Int,
    estadoPorMes: Map<Int, EstadoPago>,
    onSeleccionarMes: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography

    LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(mesesCortos) { (numMes, nombre) ->
            val seleccionado = numMes == mesSeleccionado
            val estado = estadoPorMes[numMes]
            val dotColor = estado?.estiloChip()?.texto ?: Color.Transparent

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (seleccionado) ComunifyTeal else ComunifyCard,
                border = if (seleccionado) null else BorderStroke(1.dp, ComunifyBorder),
                modifier = Modifier.clickable { onSeleccionarMes(numMes) }
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = nombre,
                        style = typography.labelMedium.copy(
                            fontWeight = if (seleccionado) FontWeight.SemiBold else FontWeight.Normal
                        ),
                        color = if (seleccionado) scheme.onPrimary else scheme.onSurface
                    )
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(if (seleccionado && estado != null) scheme.onPrimary else dotColor)
                    )
                }
            }
        }
    }
}

@Composable
fun BadgeEstadoPago(
    estado: EstadoPago,
    textoOverride: String? = null
) {
    val estilo = estado.estiloChip()
    Surface(
        color = estilo.fondo,
        shape = RoundedCornerShape(999.dp),
        border = BorderStroke(1.dp, estilo.borde)
    ) {
        Text(
            text = textoOverride ?: estilo.etiqueta,
            style = MaterialTheme.typography.labelMedium,
            color = estilo.texto,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun TarjetaKpi(
    titulo: String,
    valor: String,
    modifier: Modifier = Modifier,
    colorValor: Color = MaterialTheme.colorScheme.onSurface,
    subtitulo: String? = null
) {
    val typography = MaterialTheme.typography

    TarjetaHistorialBase(modifier = modifier) {
        Text(
            text = titulo,
            style = typography.bodySmall,
            color = ComunifyTextSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = valor,
            style = typography.headlineSmall,
            color = colorValor
        )
        if (subtitulo != null) {
            Text(
                text = subtitulo,
                style = typography.labelSmall,
                color = ComunifyTextSecondary
            )
        }
    }
}

@Composable
fun TarjetaPresupuestoComunidad(
    totalGastado: BigDecimal,
    presupuestoMensual: BigDecimal,
    saldoCuenta: BigDecimal,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography

    val progreso = if (presupuestoMensual > BigDecimal.ZERO) {
        totalGastado.divide(presupuestoMensual, 4, RoundingMode.HALF_UP)
            .toFloat()
            .coerceIn(0f, 1f)
    } else 0f

    val colorBarra = if (totalGastado > presupuestoMensual) ComunifyCoral else ComunifyNavy

    TarjetaHistorialBase(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Gastado en el mes", style = typography.bodySmall, color = ComunifyTextSecondary)
                Text(
                    text = "${totalGastado.aEuros()} / ${presupuestoMensual.aEuros()}",
                    style = typography.titleMedium,
                    color = scheme.onSurface
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("Saldo en cuenta", style = typography.bodySmall, color = ComunifyTextSecondary)
                Text(
                    text = saldoCuenta.aEuros(),
                    style = typography.titleMedium,
                    color = scheme.primary
                )
            }
        }

        LinearProgressIndicator(
            progress = { progreso },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(999.dp)),
            color = colorBarra,
            trackColor = ComunifyWell
        )
    }
}

@Composable
fun TarjetaReciboVecino(
    recibo: ReciboVecinoUi,
    onVerRecibo: (ReciboVecinoUi) -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography
    val gasto = recibo.gasto
    val detalle = recibo.detalle

    val textoEstado = when {
        detalle.estado == EstadoPago.PAGADO && detalle.fechaPago != null ->
            "Pagado el ${detalle.fechaPago.format(formatoFecha)}"
        detalle.estado == EstadoPago.PENDIENTE ->
            "Vence ${detalle.fechaLimite.format(formatoFecha)}"
        else -> "Vencido"
    }

    TarjetaHistorialBase(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = gasto.concepto,
                    style = typography.titleSmall,
                    color = scheme.onSurface
                )
                Text(
                    text = buildString {
                        append(gasto.categoria.nombreVisible)
                        if (gasto.tipo == TipoGasto.DERRAMA) append(" • Derrama")
                    },
                    style = typography.bodySmall,
                    color = ComunifyTextSecondary
                )
            }
            Text(
                text = detalle.importe.aEuros(),
                style = typography.titleMedium,
                color = scheme.onSurface
            )
        }

        if (!detalle.observaciones.isNullOrBlank()) {
            Text(
                text = detalle.observaciones,
                style = typography.bodySmall,
                color = ComunifyTextSecondary
            )
        }

        HorizontalDivider(color = ComunifyBorder)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BadgeEstadoPago(estado = detalle.estado, textoOverride = textoEstado)
            TextButton(
                onClick = { onVerRecibo(recibo) },
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Description,
                    contentDescription = "Ver justificante",
                    tint = scheme.primary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text("Justificante", style = typography.labelLarge, color = scheme.primary)
            }
        }
    }
}

@Composable
fun TarjetaGastoComunidad(
    gasto: Gasto,
    esAdmin: Boolean,
    onVerFactura: (Gasto) -> Unit,
    onEditarGasto: (Gasto) -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography

    TarjetaHistorialBase(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = gasto.concepto,
                    style = typography.titleSmall,
                    color = scheme.onSurface
                )
                Text(
                    text = gasto.proveedor ?: "Sin proveedor",
                    style = typography.bodySmall,
                    color = ComunifyTextSecondary
                )
            }
            Text(
                text = gasto.importe.aEuros(),
                style = typography.titleMedium,
                color = scheme.onSurface
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = ChipInfoFondo,
                shape = RoundedCornerShape(6.dp),
                border = BorderStroke(1.dp, ChipInfoBorde)
            ) {
                Text(
                    text = gasto.categoria.nombreVisible,
                    style = typography.labelMedium,
                    color = ChipInfoTexto,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
            Text(
                text = gasto.fecha.format(formatoFecha),
                style = typography.bodySmall,
                color = ComunifyTextSecondary
            )
        }

        HorizontalDivider(color = ComunifyBorder)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (gasto.tipo == TipoGasto.DERRAMA) "Derrama extraordinaria" else "Gasto ordinario",
                style = typography.bodySmall,
                color = ComunifyTextSecondary
            )
            Row {
                if (!gasto.urlFactura.isNullOrBlank()) {
                    IconButton(onClick = { onVerFactura(gasto) }) {
                        Icon(
                            imageVector = Icons.Outlined.PictureAsPdf,
                            contentDescription = "Ver factura PDF",
                            tint = scheme.primary
                        )
                    }
                }
                if (esAdmin) {
                    IconButton(onClick = { onEditarGasto(gasto) }) {
                        Icon(
                            imageVector = Icons.Outlined.Edit,
                            contentDescription = "Editar gasto",
                            tint = ComunifyTextSecondary
                        )
                    }
                }
            }
        }
    }
}