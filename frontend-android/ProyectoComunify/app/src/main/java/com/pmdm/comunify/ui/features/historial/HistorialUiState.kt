package com.pmdm.comunify.ui.features.historial

import com.pmdm.comunify.models.CategoriaGasto
import com.pmdm.comunify.models.DetalleGasto
import com.pmdm.comunify.models.EstadoPago
import com.pmdm.comunify.models.Gasto
import java.math.BigDecimal

data class ReciboVecinoUi(
    val detalle: DetalleGasto,
    val gasto: Gasto
)

enum class VistaHistorial {
    MIS_GASTOS, // Rol Propietario (Pantalla 1)
    COMUNIDAD   // Rol Administrador / Transparencia (Pantalla 2)
}

data class HistorialUiState(
    val vistaActiva: VistaHistorial = VistaHistorial.MIS_GASTOS,
    val esAdmin: Boolean = false,

    // Filtros comunes
    val anioSeleccionado: Int = 2026,
    val mesSeleccionado: Int = 12, // 1..12

    // Datos Pantalla 1: Propietario
    val viviendaSeleccionada: String = "Portal B - 3ºA",
    val recibosMesVecino: List<ReciboVecinoUi> = emptyList(),
    val estadoPorMes: Map<Int, EstadoPago> = emptyMap(),
    val totalMesVecino: BigDecimal = BigDecimal.ZERO,
    val deudaPendienteVecino: BigDecimal = BigDecimal.ZERO,

    // Datos Pantalla 2: Comunidad
    val busqueda: String = "",
    val categoriaSeleccionada: CategoriaGasto? = null,
    val gastosComunidadFiltrados: List<Gasto> = emptyList(),
    val totalGastadoComunidadMes: BigDecimal = BigDecimal.ZERO,
    val presupuestoMensual: BigDecimal = BigDecimal("4000.00"),
    val saldoCuentaComunidad: BigDecimal = BigDecimal("12450.00")
)