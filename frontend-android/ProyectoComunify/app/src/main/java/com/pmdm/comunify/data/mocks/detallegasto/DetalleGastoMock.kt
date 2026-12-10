package com.balmistech.comunify.mock

import com.balmistech.comunify.model.DetalleGasto
import com.balmistech.comunify.model.EstadoPago
import com.balmistech.comunify.model.MetodoPago
import java.math.BigDecimal
import java.time.LocalDate

object DetalleGastoMock {

    fun obtenerLista(): List<DetalleGasto> = listOf(
        DetalleGasto(
            id = 1L,
            usuarioId = 1L,
            gastoId = 1L,
            importe = BigDecimal("45.50"),
            estado = EstadoPago.PAGADO,
            fechaLimite = LocalDate.of(2026, 12, 10),
            fechaPago = LocalDate.of(2026, 12, 2),
            metodoPago = MetodoPago.TARJETA,
            observaciones = "Pago domiciliado"
        ),
        DetalleGasto(
            id = 2L,
            usuarioId = 1L,
            gastoId = 2L,
            importe = BigDecimal("32.00"),
            estado = EstadoPago.PENDIENTE,
            fechaLimite = LocalDate.of(2026, 12, 20)
        ),
        DetalleGasto(
            id = 3L,
            usuarioId = 2L,
            gastoId = 1L,
            importe = BigDecimal("45.50"),
            estado = EstadoPago.VENCIDO,
            fechaLimite = LocalDate.of(2026, 11, 30),
            observaciones = "Pendiente de aviso"
        ),
        DetalleGasto(
            id = 4L,
            usuarioId = 2L,
            gastoId = 2L,
            importe = BigDecimal("32.00"),
            estado = EstadoPago.PAGADO,
            fechaLimite = LocalDate.of(2026, 12, 10),
            fechaPago = LocalDate.of(2026, 12, 4),
            metodoPago = MetodoPago.EFECTIVO,
            observaciones = "Entregado en mano al presidente"
        ),
        DetalleGasto(
            id = 5L,
            usuarioId = 3L,
            gastoId = 3L,
            importe = BigDecimal("150.00"),
            estado = EstadoPago.PENDIENTE,
            fechaLimite = LocalDate.of(2026, 12, 28),
            observaciones = "Derrama aprobada en junta"
        )
    )
}