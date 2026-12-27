package com.pmdm.comunify.ui.features.historial

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pmdm.comunify.data.mocks.detallegasto.DetalleGastoMock
import com.pmdm.comunify.data.mocks.gasto.GastoMock
import com.pmdm.comunify.models.CategoriaGasto
import com.pmdm.comunify.models.EstadoPago
import com.pmdm.comunify.models.Gasto
import com.pmdm.comunify.ui.composables.ComunifyTopBar
import com.pmdm.comunify.ui.theme.*
import java.math.BigDecimal

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistorialScreen(
    usuarioIdActual: Long = 1L,
    esAdmin: Boolean = false,
    viviendas: List<String> = listOf("Portal B - 3ºA", "Garaje - Plaza 12"),
    onBack: () -> Unit = {},
    onDescargarExtractoAnual: (Int, String) -> Unit = { _, _ -> },
    onVerRecibo: (ReciboVecinoUi) -> Unit = {},
    onVerFactura: (Gasto) -> Unit = {},
    onRegistrarGasto: () -> Unit = {},
    onEditarGasto: (Gasto) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography

    var vistaActiva by rememberSaveable { mutableStateOf(VistaHistorial.MIS_GASTOS) }
    var anioSeleccionado by rememberSaveable { mutableIntStateOf(2026) }
    var mesSeleccionado by rememberSaveable { mutableIntStateOf(12) }
    var viviendaSeleccionada by rememberSaveable {
        mutableStateOf(viviendas.firstOrNull().orEmpty())
    }
    var menuViviendaAbierto by remember { mutableStateOf(false) }

    // Filtros de la vista Comunidad
    var busqueda by rememberSaveable { mutableStateOf("") }
    var categoriaSeleccionada by remember { mutableStateOf<CategoriaGasto?>(null) }

    val gastosTodos = remember { GastoMock.obtenerLista() }
    val detallesTodos = remember { DetalleGastoMock.obtenerLista() }
    val gastosPorId = remember(gastosTodos) { gastosTodos.associateBy { it.id } }

    // Detalles del vecino actual en el año elegido
    val detallesVecinoAnio = remember(detallesTodos, gastosPorId, usuarioIdActual, anioSeleccionado) {
        detallesTodos.filter { detalle ->
            if (detalle.usuarioId != usuarioIdActual) return@filter false
            val gasto = gastosPorId[detalle.gastoId] ?: return@filter false
            gasto.fecha.year == anioSeleccionado
        }
    }

    // Semáforo por mes para el carrusel (prioriza VENCIDO > PENDIENTE > PAGADO)
    val estadoPorMes = remember(detallesVecinoAnio, gastosPorId) {
        (1..12).mapNotNull { mes ->
            val estadosMes = detallesVecinoAnio
                .filter { gastosPorId[it.gastoId]?.fecha?.monthValue == mes }
                .map { it.estado }
            val resumen = when {
                estadosMes.isEmpty() -> null
                EstadoPago.VENCIDO in estadosMes -> EstadoPago.VENCIDO
                EstadoPago.PENDIENTE in estadosMes -> EstadoPago.PENDIENTE
                else -> EstadoPago.PAGADO
            }
            resumen?.let { mes to it }
        }.toMap()
    }

    val recibosMesVecino = remember(detallesVecinoAnio, gastosPorId, mesSeleccionado) {
        detallesVecinoAnio
            .filter { gastosPorId[it.gastoId]?.fecha?.monthValue == mesSeleccionado }
            .mapNotNull { detalle ->
                gastosPorId[detalle.gastoId]?.let { gasto ->
                    ReciboVecinoUi(detalle = detalle, gasto = gasto)
                }
            }
    }

    val totalMesVecino = remember(recibosMesVecino) {
        recibosMesVecino.fold(BigDecimal.ZERO) { acc, item -> acc + item.detalle.importe }
    }

    val deudaPendienteVecino = remember(detallesVecinoAnio) {
        detallesVecinoAnio
            .filter { it.estado != EstadoPago.PAGADO }
            .fold(BigDecimal.ZERO) { acc, item -> acc + item.importe }
    }

    val estadoReciboMes = remember(recibosMesVecino) {
        val estados = recibosMesVecino.map { it.detalle.estado }
        when {
            estados.isEmpty() -> null
            EstadoPago.VENCIDO in estados -> EstadoPago.VENCIDO
            EstadoPago.PENDIENTE in estados -> EstadoPago.PENDIENTE
            else -> EstadoPago.PAGADO
        }
    }

    // Gastos generales de la comunidad filtrados
    val gastosComunidadMes = remember(gastosTodos, anioSeleccionado, mesSeleccionado) {
        gastosTodos.filter {
            it.fecha.year == anioSeleccionado && it.fecha.monthValue == mesSeleccionado
        }
    }

    val totalGastadoComunidadMes = remember(gastosComunidadMes) {
        gastosComunidadMes.fold(BigDecimal.ZERO) { acc, gasto -> acc + gasto.importe }
    }

    val gastosComunidadFiltrados = remember(gastosComunidadMes, busqueda, categoriaSeleccionada) {
        val texto = busqueda.trim().lowercase()
        gastosComunidadMes.filter { gasto ->
            val coincideCategoria = categoriaSeleccionada == null || gasto.categoria == categoriaSeleccionada
            val coincideTexto = texto.isBlank() ||
                    gasto.concepto.lowercase().contains(texto) ||
                    (gasto.proveedor?.lowercase()?.contains(texto) == true)
            coincideCategoria && coincideTexto
        }
    }

    val presupuestoMensual = remember { BigDecimal("4000.00") }
    val saldoCuentaComunidad = remember { BigDecimal("12450.00") }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = ComunifyCream,
        topBar = {
            Surface(
                color = ComunifyCream,
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                ComunifyTopBar(onVolver = onBack)
            }
        },
        floatingActionButton = {
            if (vistaActiva == VistaHistorial.COMUNIDAD && esAdmin) {
                FloatingActionButton(
                    onClick = onRegistrarGasto,
                    containerColor = ComunifyTeal,
                    contentColor = scheme.onPrimary
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Add,
                        contentDescription = "Registrar nuevo gasto"
                    )
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                SelectorVistaHistorial(
                    vistaActiva = vistaActiva,
                    onSeleccionarVista = { vistaActiva = it }
                )
            }

            item {
                CarruselMeses(
                    mesSeleccionado = mesSeleccionado,
                    estadoPorMes = estadoPorMes,
                    onSeleccionarMes = { mesSeleccionado = it }
                )
            }

            if (vistaActiva == VistaHistorial.MIS_GASTOS) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ExposedDropdownMenuBox(
                            expanded = menuViviendaAbierto,
                            onExpandedChange = { menuViviendaAbierto = it },
                            modifier = Modifier.weight(1f)
                        ) {
                            OutlinedTextField(
                                value = viviendaSeleccionada,
                                onValueChange = {},
                                readOnly = true,
                                singleLine = true,
                                textStyle = typography.bodyMedium,
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = menuViviendaAbierto)
                                },
                                modifier = Modifier
                                    .menuAnchor()
                                    .fillMaxWidth()
                            )
                            ExposedDropdownMenu(
                                expanded = menuViviendaAbierto,
                                onDismissRequest = { menuViviendaAbierto = false }
                            ) {
                                viviendas.forEach { vivienda ->
                                    DropdownMenuItem(
                                        text = { Text(vivienda, style = typography.bodyMedium) },
                                        onClick = {
                                            viviendaSeleccionada = vivienda
                                            menuViviendaAbierto = false
                                        }
                                    )
                                }
                            }
                        }

                        OutlinedButton(
                            onClick = { onDescargarExtractoAnual(anioSeleccionado, viviendaSeleccionada) },
                            border = BorderStroke(1.dp, ComunifyBorderStrong)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Download,
                                contentDescription = null,
                                tint = scheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text("PDF $anioSeleccionado", style = typography.labelLarge, color = scheme.primary)
                        }
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        TarjetaKpi(
                            titulo = "Total del mes",
                            valor = totalMesVecino.aEuros(),
                            modifier = Modifier.weight(1f)
                        )
                        TarjetaKpi(
                            titulo = "Saldo pendiente",
                            valor = deudaPendienteVecino.aEuros(),
                            colorValor = if (deudaPendienteVecino > BigDecimal.ZERO) {
                                ComunifyCoral
                            } else {
                                ComunifySuccess
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                if (estadoReciboMes != null) {
                    item {
                        Surface(
                            color = ComunifyCard,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, ComunifyBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Estado del recibo",
                                    style = typography.bodyMedium,
                                    color = ComunifyTextSecondary
                                )
                                BadgeEstadoPago(estado = estadoReciboMes)
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = "Desglose de conceptos",
                        style = typography.titleMedium,
                        color = scheme.onSurface
                    )
                }

                if (recibosMesVecino.isEmpty()) {
                    item {
                        TarjetaEstadoVacio("No hay recibos asignados en este mes.")
                    }
                } else {
                    items(recibosMesVecino, key = { it.detalle.id ?: it.gasto.id ?: it.hashCode() }) { recibo ->
                        TarjetaReciboVecino(
                            recibo = recibo,
                            onVerRecibo = onVerRecibo
                        )
                    }
                }
            } else {
                item {
                    TarjetaPresupuestoComunidad(
                        totalGastado = totalGastadoComunidadMes,
                        presupuestoMensual = presupuestoMensual,
                        saldoCuenta = saldoCuentaComunidad
                    )
                }

                item {
                    OutlinedTextField(
                        value = busqueda,
                        onValueChange = { busqueda = it },
                        singleLine = true,
                        placeholder = {
                            Text(
                                "Buscar por concepto o proveedor",
                                style = typography.bodyMedium,
                                color = ComunifyTextSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Search,
                                contentDescription = null,
                                tint = ComunifyTextSecondary
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = categoriaSeleccionada == null,
                                onClick = { categoriaSeleccionada = null },
                                label = { Text("Todas", style = typography.labelMedium) }
                            )
                        }
                        items(CategoriaGasto.entries) { categoria ->
                            FilterChip(
                                selected = categoriaSeleccionada == categoria,
                                onClick = {
                                    categoriaSeleccionada =
                                        if (categoriaSeleccionada == categoria) null else categoria
                                },
                                label = { Text(categoria.nombreVisible, style = typography.labelMedium) }
                            )
                        }
                    }
                }

                if (gastosComunidadFiltrados.isEmpty()) {
                    item {
                        TarjetaEstadoVacio("Sin gastos que coincidan con el filtro.")
                    }
                } else {
                    items(gastosComunidadFiltrados, key = { it.id ?: it.hashCode() }) { gasto ->
                        TarjetaGastoComunidad(
                            gasto = gasto,
                            esAdmin = esAdmin,
                            onVerFactura = onVerFactura,
                            onEditarGasto = onEditarGasto
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TarjetaEstadoVacio(mensaje: String) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .background(ComunifyCard, RoundedCornerShape(14.dp)),
        shape = RoundedCornerShape(14.dp),
        color = ComunifyCard,
        border = BorderStroke(1.dp, ComunifyBorder)
    ) {
        Box(
            modifier = Modifier.padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = mensaje,
                style = MaterialTheme.typography.bodyMedium,
                color = ComunifyTextSecondary
            )
        }
    }
}

@Preview(
    name = "Historial - Propietario (390dp)",
    widthDp = 390,
    heightDp = 844,
    showBackground = true
)
@Composable
private fun HistorialScreenPropietarioPreview() {
    ComunifyTheme {
        HistorialScreen(
            usuarioIdActual = 1L,
            esAdmin = false
        )
    }
}

@Preview(
    name = "Historial - Comunidad Admin (390dp)",
    widthDp = 390,
    heightDp = 844,
    showBackground = true
)
@Composable
private fun HistorialScreenComunidadAdminPreview() {
    ComunifyTheme {
        HistorialScreen(
            usuarioIdActual = 1L,
            esAdmin = true
        )
    }
}