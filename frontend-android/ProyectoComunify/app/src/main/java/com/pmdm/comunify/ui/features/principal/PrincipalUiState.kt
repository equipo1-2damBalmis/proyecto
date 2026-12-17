package com.pmdm.comunify.ui.features.principal

import androidx.compose.ui.graphics.Color
import java.math.BigDecimal
import java.text.NumberFormat
import java.util.Locale

enum class PrincipalTab(val label: String) {
    INICIO("Inicio"),
    CHATS("Chats"),
    HISTORIAL("Historial"),
    COMUNIDAD("Comunidad")
}

enum class TipoAvisoUi(val etiqueta: String) {
    URGENTE("URGENTE"),
    RECORDATORIO("PAGO"),
    COMUNICADO("COMUNICADO"),
    AVISO("AVISO")
}

data class CuotaPendienteUi(
    val detalleGastoId: Long,
    val titulo: String,
    val importe: BigDecimal,
    val descripcionPeriodo: String,
    val etiquetaPlazo: String,
    val estaVencida: Boolean,
    val saldoTrasPago: BigDecimal = BigDecimal.ZERO
)

data class CategoriaGastoUi(
    val nombre: String,
    val importe: BigDecimal,
    val color: Color
)

data class AvisoUi(
    val id: Int,
    val tipo: TipoAvisoUi,
    val titulo: String,
    val descripcion: String,
    val fechaRelativa: String,
    val accionSecundaria: String? = null
)

data class ConserjeUi(
    val etiquetaRol: String,
    val nombre: String,
    val horario: String,
    val telefono: String
)

data class PrincipalUiState(
    val nombreUsuario: String = "",
    val ubicacionVivienda: String = "",
    val totalVecinos: Int = 0,
    val presidencia: String = "",
    val cuotaPendiente: CuotaPendienteUi? = null,
    val etiquetaPeriodoGastos: String = "",
    val totalGastosPorVecino: BigDecimal = BigDecimal.ZERO,
    val desgloseGastos: List<CategoriaGastoUi> = emptyList(),
    val avisos: List<AvisoUi> = emptyList(),
    val avisosNuevosCount: Int = 0,
    val mostrarTodosAvisos: Boolean = false,
    val conserje: ConserjeUi? = null,
    val tabSeleccionada: PrincipalTab = PrincipalTab.INICIO,
    val mensajesSinLeer: Int = 0,
    val mostrarDialogoPago: Boolean = false,
    val mostrarDialogoDesglose: Boolean = false,
    val mensajeFeedback: String? = null
)

internal fun formatEuros(importe: BigDecimal): String =
    NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-ES")).format(importe)