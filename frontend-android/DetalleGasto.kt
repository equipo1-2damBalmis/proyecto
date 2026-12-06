package com.balmistech.comunify.model

import java.math.BigDecimal
import java.math.RoundingMode
import java.time.LocalDate
import java.time.LocalDateTime

data class DetalleGasto(
    val id: Long? = null,
    val usuarioId: Long,
    val gastoId: Long,
    val importe: BigDecimal,
    val estado: EstadoPago = EstadoPago.PENDIENTE,
    val fechaLimite: LocalDate,
    val fechaPago: LocalDate? = null,
    val metodoPago: MetodoPago? = null,
    val observaciones: String? = null,
    val fechaRegistro: LocalDateTime = LocalDateTime.now()
) {
    init {
        require(importe > BigDecimal.ZERO) { "El importe debe ser mayor que 0" }
    }

    /** Devuelve el estado actualizado comprobando si ya ha pasado la fecha límite. */
    fun estadoActual(hoy: LocalDate = LocalDate.now()): EstadoPago =
        if (estado == EstadoPago.PENDIENTE && hoy.isAfter(fechaLimite)) {
            EstadoPago.VENCIDO
        } else {
            estado
        }

    /** Devuelve una nueva instancia marcada como pagada (inmutable para Compose/UiState). */
    fun marcarComoPagado(
        metodo: MetodoPago,
        nota: String? = null,
        fecha: LocalDate = LocalDate.now()
    ): DetalleGasto = copy(
        estado = EstadoPago.PAGADO,
        metodoPago = metodo,
        fechaPago = fecha,
        observaciones = nota?.trim()?.takeIf { it.isNotEmpty() } ?: observaciones
    )

    fun calcularImportePendiente(hoy: LocalDate = LocalDate.now()): BigDecimal =
        if (estadoActual(hoy) == EstadoPago.PAGADO) {
            BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP)
        } else {
            importe.setScale(2, RoundingMode.HALF_UP)
        }

    fun estaPagado(hoy: LocalDate = LocalDate.now()): Boolean =
        estadoActual(hoy) == EstadoPago.PAGADO
}