package com.pmdm.comunify.data.mocks.gasto

import com.pmdm.comunify.models.CategoriaGasto
import com.pmdm.comunify.models.Gasto
import com.pmdm.comunify.models.TipoGasto
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

object GastoMock {

    private const val ADMIN_ID = 1L

    fun obtenerLista(): List<Gasto> = listOf(
        // --- IDs 1, 2 y 3 enlazados directamente con tu DetalleGastoMock ---
        Gasto(
            id = 1L,
            concepto = "Cuota ordinaria comunidad",
            descripcion = "Gestión administrativa y gastos generales (reparto por coeficiente).",
            categoria = CategoriaGasto.ADMINISTRACION,
            tipo = TipoGasto.ORDINARIO,
            importe = BigDecimal("2100.00"),
            fecha = LocalDate.of(2026, 12, 1),
            proveedor = "Comunidad / Administración",
            numeroFactura = "ORD-2026-12",
            urlFactura = null,
            registradoPorId = ADMIN_ID,
            fechaRegistro = LocalDateTime.of(2026, 12, 1, 9, 0)
        ),
        Gasto(
            id = 2L,
            concepto = "Mantenimiento mensual ascensor",
            descripcion = "Revisión preventiva y servicio 24h.",
            categoria = CategoriaGasto.ASCENSOR,
            tipo = TipoGasto.ORDINARIO,
            importe = BigDecimal("420.00"),
            fecha = LocalDate.of(2026, 12, 3),
            proveedor = "OTIS",
            numeroFactura = "FAC-2026-1204",
            urlFactura = "https://example.com/facturas/fac-2026-1204.pdf",
            registradoPorId = ADMIN_ID,
            fechaRegistro = LocalDateTime.of(2026, 12, 3, 10, 15)
        ),
        Gasto(
            id = 3L,
            concepto = "Derrama 2/4: Rehabilitación fachada",
            descripcion = "Cuota 2 de 4 aprobada en junta extraordinaria.",
            categoria = CategoriaGasto.REPARACION,
            tipo = TipoGasto.DERRAMA,
            importe = BigDecimal("1500.00"),
            fecha = LocalDate.of(2026, 12, 15),
            proveedor = "Reformas Fachadas Alicante",
            numeroFactura = "DER-2026-02",
            urlFactura = "https://example.com/facturas/der-2026-02.pdf",
            registradoPorId = ADMIN_ID,
            fechaRegistro = LocalDateTime.of(2026, 12, 15, 12, 0)
        ),

        // --- Otros gastos de meses anteriores para dar vida al carrusel y la vista de Comunidad ---
        Gasto(
            id = 4L,
            concepto = "Limpieza zonas comunes",
            descripcion = "Portales, escaleras y garaje.",
            categoria = CategoriaGasto.LIMPIEZA,
            tipo = TipoGasto.ORDINARIO,
            importe = BigDecimal("540.00"),
            fecha = LocalDate.of(2026, 11, 5),
            proveedor = "Limpiezas Levante S.L.",
            numeroFactura = "FAC-2026-1119",
            urlFactura = "https://example.com/facturas/fac-2026-1119.pdf",
            registradoPorId = ADMIN_ID,
            fechaRegistro = LocalDateTime.of(2026, 11, 5, 11, 30)
        ),
        Gasto(
            id = 5L,
            concepto = "Factura luz zonas comunes",
            descripcion = "Alumbrado escaleras, rellanos y cuarto de bombas.",
            categoria = CategoriaGasto.LUZ,
            tipo = TipoGasto.ORDINARIO,
            importe = BigDecimal("360.00"),
            fecha = LocalDate.of(2026, 11, 12),
            proveedor = "Iberdrola Clientes",
            numeroFactura = "FAC-2026-1182",
            urlFactura = "https://example.com/facturas/fac-2026-1182.pdf",
            registradoPorId = ADMIN_ID,
            fechaRegistro = LocalDateTime.of(2026, 11, 12, 16, 0)
        ),
        Gasto(
            id = 6L,
            concepto = "Seguro multirriesgo comunidad",
            descripcion = "Póliza de edificio y responsabilidad civil.",
            categoria = CategoriaGasto.SEGURO,
            tipo = TipoGasto.ORDINARIO,
            importe = BigDecimal("680.00"),
            fecha = LocalDate.of(2026, 10, 14),
            proveedor = "Mapfre Empresas",
            numeroFactura = "SEG-2026-104",
            urlFactura = "https://example.com/facturas/seg-2026-104.pdf",
            registradoPorId = ADMIN_ID,
            fechaRegistro = LocalDateTime.of(2026, 10, 14, 10, 45)
        )
    )

    fun porMes(year: Int, month: Int): List<Gasto> =
        obtenerLista().filter { it.fecha.year == year && it.fecha.monthValue == month }

    fun porId(id: Long): Gasto? =
        obtenerLista().firstOrNull { it.id == id }
}