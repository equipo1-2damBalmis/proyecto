package com.pmdm.comunify.models

import java.math.BigDecimal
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
)
