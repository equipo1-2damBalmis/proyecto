package com.balmistech.comunify.domain.model

import java.math.BigDecimal
import java.math.RoundingMode
import java.text.NumberFormat
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.YearMonth
import java.util.Locale

/**
 * Gasto de la comunidad (una factura o una derrama).
 * Es el gasto TOTAL; lo que paga cada vivienda se calcula en Cuota.
 *
 * Modelo de dominio puro: sin anotaciones de Retrofit/Gson/Room.
 * La conversión desde/hacia JSON se hace en un GastoDto en la capa data.
 */
data class Gasto(
    val id: Long? = null,
    /** Título corto, p. ej. "Factura luz zonas comunes". */
    val concepto: String,
    val descripcion: String? = null,
    val categoria: CategoriaGasto,
    val tipo: TipoGasto = TipoGasto.ORDINARIO,
    /** Importe total en euros (BigDecimal para no perder céntimos). */
    val importe: BigDecimal,
    /** Fecha de la factura. Sirve para agrupar el historial por meses. */
    val fecha: LocalDate,
    val proveedor: String? = null,
    val numeroFactura: String? = null,
    /** Ruta o URL del PDF/imagen de la factura (opcional). */
    val urlFactura: String? = null,
    /** Id del administrador que lo registró. */
    val registradoPorId: Long? = null,
    /** Lo pone la API al guardar. */
    val fechaRegistro: LocalDateTime? = null
) {
    init {
        require(concepto.isNotBlank()) { "El concepto no puede estar vacío" }
        require(importe.signum() > 0) { "El importe debe ser mayor que 0" }
    }

    /** true si es una derrama extraordinaria. */
    val esDerrama: Boolean
        get() = tipo == TipoGasto.DERRAMA

    /** Mes y año del gasto, para agrupar en "Historial Gastos" (groupBy { it.mesAnio }). */
    val mesAnio: YearMonth
        get() = YearMonth.from(fecha)

    /** Importe listo para la UI: "125,50 €". */
    val importeFormateado: String
        get() = NumberFormat.getCurrencyInstance(Locale("es", "ES"))
            .format(importe.setScale(2, RoundingMode.HALF_UP))
}
