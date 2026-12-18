package com.pmdm.comunify.ui.features.principal

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.pmdm.comunify.data.mocks.detallegasto.DetalleGastoMock
import com.pmdm.comunify.data.mocks.usuario.UsuarioMock
import com.pmdm.comunify.models.Alcance
import com.pmdm.comunify.models.Aviso
import com.pmdm.comunify.models.CategoriaGasto
import com.pmdm.comunify.models.Destino
import com.pmdm.comunify.models.DetalleGasto
import com.pmdm.comunify.models.EstadoPago
import com.pmdm.comunify.models.Gasto
import com.pmdm.comunify.models.MetodoPago
import com.pmdm.comunify.models.TipoAviso
import com.pmdm.comunify.models.TipoGasto
import com.pmdm.comunify.models.Usuario
import com.pmdm.comunify.ui.theme.ComunifyCoral
import com.pmdm.comunify.ui.theme.ComunifyHoney
import com.pmdm.comunify.ui.theme.ComunifyNavy
import com.pmdm.comunify.ui.theme.ComunifySuccess
import com.pmdm.comunify.ui.theme.ComunifyTeal
import com.pmdm.comunify.ui.theme.Primary
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.math.BigDecimal
import java.math.RoundingMode
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class PrincipalViewModel @Inject constructor() : ViewModel() {

    // Cambia este ID entre 1, 2 o 3 para probar distintos vecinos de UsuarioMock y DetalleGastoMock
    private val usuarioActualId: Int = 3

    private var detallesGasto: List<DetalleGasto> = DetalleGastoMock.obtenerLista()
    private val gastosComunidad: List<Gasto> = crearGastosEjemplo()
    private val avisosComunidad: List<Aviso> = crearAvisosEjemplo()

    private val _uiState = MutableStateFlow(construirUiState())
    val uiState: StateFlow<PrincipalUiState> = _uiState.asStateFlow()

    fun onEvent(event: PrincipalEvent) {
        when (event) {
            PrincipalEvent.OnAbrirPago -> {
                _uiState.update { it.copy(mostrarDialogoPago = true) }
            }

            PrincipalEvent.OnCerrarDialogoPago -> {
                _uiState.update { it.copy(mostrarDialogoPago = false) }
            }

            is PrincipalEvent.OnConfirmarPago -> {
                registrarPagoCuota(event.metodoPago)
            }

            PrincipalEvent.OnAbrirDesglose -> {
                _uiState.update { it.copy(mostrarDialogoDesglose = true) }
            }

            PrincipalEvent.OnCerrarDialogoDesglose -> {
                _uiState.update { it.copy(mostrarDialogoDesglose = false) }
            }

            PrincipalEvent.OnToggleVerTodosAvisos -> {
                _uiState.update { it.copy(mostrarTodosAvisos = !it.mostrarTodosAvisos) }
            }

            is PrincipalEvent.OnAvisoClick -> {
                _uiState.update {
                    it.copy(mensajeFeedback = "Aviso: ${event.aviso.titulo}")
                }
            }

            PrincipalEvent.OnLlamarConserje -> {
                val contacto = _uiState.value.conserje
                _uiState.update {
                    it.copy(
                        mensajeFeedback = if (contacto != null) {
                            "Llamando a ${contacto.nombre} (${contacto.telefono})..."
                        } else {
                            "Contacto no disponible"
                        }
                    )
                }
            }

            PrincipalEvent.OnPerfilClick -> {
                _uiState.update {
                    it.copy(mensajeFeedback = "Perfil de ${it.nombreUsuario}")
                }
            }

            is PrincipalEvent.OnTabSeleccionada -> {
                _uiState.update { it.copy(tabSeleccionada = event.tab) }
            }

            PrincipalEvent.OnMensajeMostrado -> {
                _uiState.update { it.copy(mensajeFeedback = null) }
            }
        }
    }

    private fun registrarPagoCuota(metodo: MetodoPago) {
        val cuotaActual = _uiState.value.cuotaPendiente ?: return

        detallesGasto = detallesGasto.map { detalle ->
            if (detalle.id == cuotaActual.detalleGastoId) {
                detalle.marcarComoPagado(
                    metodo = metodo,
                    nota = "Pagado desde app móvil"
                )
            } else {
                detalle
            }
        }

        _uiState.value = construirUiState().copy(
            tabSeleccionada = _uiState.value.tabSeleccionada,
            mostrarTodosAvisos = _uiState.value.mostrarTodosAvisos,
            mostrarDialogoPago = false,
            mensajeFeedback = "Pago de ${formatEuros(cuotaActual.importe)} registrado (${metodo.nombreVisible})"
        )
    }

    private fun construirUiState(): PrincipalUiState {
        val hoy = LocalDate.now()
        val ahora = LocalDateTime.now()
        val localeEs = Locale.forLanguageTag("es-ES")

        val usuariosActivos = UsuarioMock.listarActivos()
        val usuarioActual = UsuarioMock.buscarPorId(usuarioActualId)
            ?: usuariosActivos.firstOrNull()
            ?: UsuarioMock.crearUsuario()

        val presidente = usuariosActivos.firstOrNull { it.rol == Usuario.Rol.PRESIDENTE }
        val administrador = usuariosActivos.firstOrNull { it.rol == Usuario.Rol.ADMINISTRADOR }

        val nombreCorto = usuarioActual.nombreCompleto.substringBefore(" ").ifBlank { "Vecino" }
        val puerta = usuarioActual.vivienda?.let { "Puerta $it" } ?: "Sin vivienda asignada"
        val textoPresidencia = presidente?.let {
            val partes = it.nombreCompleto.split(" ")
            val abreviado = if (partes.size >= 2) "${partes[0]} ${partes[1].first()}." else it.nombreCompleto
            val viv = it.vivienda?.let { v -> " ($v)" } ?: ""
            "$abreviado$viv"
        } ?: "Sin asignar"

        val misPendientes = detallesGasto
            .filter { it.usuarioId == usuarioActual.id.toLong() && !it.estaPagado(hoy) }
            .sortedBy { it.fechaLimite }

        val cuotaPrincipal = misPendientes.firstOrNull()?.let { detalle ->
            val gastoAsociado = gastosComunidad.find { it.id == detalle.gastoId }
            val saldoRestante = misPendientes
                .drop(1)
                .fold(BigDecimal.ZERO) { acc, item -> acc + item.calcularImportePendiente(hoy) }

            val dias = ChronoUnit.DAYS.between(hoy, detalle.fechaLimite).toInt()
            val esVencida = detalle.estadoActual(hoy) == EstadoPago.VENCIDO
            val etiquetaPlazo = when {
                dias < 0 -> "Vencido hace ${-dias} d"
                dias == 0 -> "Vence hoy"
                dias == 1 -> "Vence mañana"
                else -> "Vence en $dias días"
            }

            val mesFormato = gastoAsociado?.fecha?.format(
                DateTimeFormatter.ofPattern("MMMM yyyy", localeEs)
            )?.replaceFirstChar { it.uppercase() } ?: "Periodo actual"

            val detalleTexto = buildString {
                append(gastoAsociado?.concepto ?: "Cuota comunitaria")
                append(" • ")
                append(mesFormato)
                if (!detalle.observaciones.isNullOrBlank()) {
                    append(" (${detalle.observaciones})")
                }
            }

            CuotaPendienteUi(
                detalleGastoId = detalle.id ?: 0L,
                titulo = if (esVencida) "Tienes un recibo vencido:" else "Tienes una cuota pendiente:",
                importe = detalle.importe,
                descripcionPeriodo = detalleTexto,
                etiquetaPlazo = etiquetaPlazo,
                estaVencida = esVencida,
                saldoTrasPago = saldoRestante
            )
        }

        val ultimoMes = gastosComunidad.maxOfOrNull { it.mesAnio }
        val gastosMes = gastosComunidad.filter { it.mesAnio == ultimoMes }
        val divisorVecinos = BigDecimal(usuariosActivos.size.coerceAtLeast(1))

        val categoriasUi = gastosMes
            .groupBy { it.categoria }
            .map { (categoria, lista) ->
                val sumaTotal = lista.fold(BigDecimal.ZERO) { acc, g -> acc + g.importe }
                val porVecino = sumaTotal.divide(divisorVecinos, 2, RoundingMode.HALF_UP)
                CategoriaGastoUi(
                    nombre = categoria.nombreVisible,
                    importe = porVecino,
                    color = colorParaCategoria(categoria)
                )
            }
            .sortedByDescending { it.importe }

        val etiquetaMes = ultimoMes?.format(
            DateTimeFormatter.ofPattern("MMM yyyy", localeEs)
        )?.uppercase(localeEs) ?: "MES ACTUAL"

        val totalPorVecino = categoriasUi.fold(BigDecimal.ZERO) { acc, item -> acc + item.importe }

        val avisosUi = avisosComunidad
            .filter { aviso ->
                val vigente = aviso.fechaExpiracion == null || aviso.fechaExpiracion.isAfter(ahora)
                val esParaMi = aviso.destinos.any { destino ->
                    destino.alcance == Alcance.Comunidad ||
                            (destino.alcance == Alcance.Vivienda && destino.idDestino == usuarioActual.id)
                }
                vigente && esParaMi
            }
            .sortedWith(
                compareByDescending<Aviso> { it.destacado }
                    .thenByDescending { it.fechaCreacion }
            )
            .map { aviso ->
                AvisoUi(
                    id = aviso.id,
                    tipo = mapearTipoAviso(aviso),
                    titulo = aviso.titulo,
                    descripcion = aviso.contenido,
                    fechaRelativa = formatearFechaRelativa(aviso.fechaCreacion, ahora),
                    accionSecundaria = aviso.adjuntos.firstOrNull()?.let { "Adjunto: $it" }
                )
            }

        val contacto = administrador?.let {
            ConserjeUi(
                etiquetaRol = "Administración",
                nombre = it.nombreCompleto,
                horario = "Atención de lunes a viernes hasta las 20:00 h",
                telefono = it.telefono ?: "Sin teléfono"
            )
        }

        return PrincipalUiState(
            nombreUsuario = nombreCorto,
            ubicacionVivienda = "Comunidad Comunify • $puerta",
            totalVecinos = usuariosActivos.size,
            presidencia = textoPresidencia,
            cuotaPendiente = cuotaPrincipal,
            etiquetaPeriodoGastos = "TOTAL $etiquetaMes",
            totalGastosPorVecino = totalPorVecino,
            desgloseGastos = categoriasUi,
            avisos = avisosUi,
            avisosNuevosCount = avisosUi.count { it.tipo == TipoAvisoUi.URGENTE || it.tipo == TipoAvisoUi.RECORDATORIO }
                .coerceAtLeast(avisosUi.size.coerceAtMost(3)),
            conserje = contacto,
            tabSeleccionada = PrincipalTab.INICIO,
            mensajesSinLeer = 3
        )
    }

    private fun mapearTipoAviso(aviso: Aviso): TipoAvisoUi = when {
        aviso.destacado && aviso.tipo == TipoAviso.Aviso -> TipoAvisoUi.URGENTE
        aviso.tipo == TipoAviso.RecordatorioPago -> TipoAvisoUi.RECORDATORIO
        aviso.tipo == TipoAviso.Comunicado -> TipoAvisoUi.COMUNICADO
        else -> TipoAvisoUi.AVISO
    }

    private fun colorParaCategoria(categoria: CategoriaGasto): Color = when (categoria) {
        CategoriaGasto.LIMPIEZA, CategoriaGasto.MANTENIMIENTO -> ComunifyNavy
        CategoriaGasto.AGUA, CategoriaGasto.LUZ -> ComunifyTeal
        CategoriaGasto.ASCENSOR, CategoriaGasto.REPARACION -> ComunifyCoral
        CategoriaGasto.SEGURO, CategoriaGasto.ADMINISTRACION -> Primary
        CategoriaGasto.JARDINERIA, CategoriaGasto.PISCINA -> ComunifySuccess
        CategoriaGasto.OTROS -> ComunifyHoney
    }

    private fun formatearFechaRelativa(fecha: LocalDateTime, ahora: LocalDateTime): String {
        val dias = ChronoUnit.DAYS.between(fecha.toLocalDate(), ahora.toLocalDate())
        return when {
            dias <= 0L -> "Hoy • ${fecha.format(DateTimeFormatter.ofPattern("HH:mm"))}"
            dias == 1L -> "Ayer"
            else -> "Hace $dias días"
        }
    }

    /**
     * TODO: Sustituir por GastoMock cuando se suba a data/mocks/gasto/.
     */
    private fun crearGastosEjemplo(): List<Gasto> = listOf(
        Gasto(
            id = 1L,
            concepto = "Factura agua zonas comunes",
            categoria = CategoriaGasto.AGUA,
            tipo = TipoGasto.ORDINARIO,
            importe = BigDecimal("155.40"),
            fecha = LocalDate.of(2026, 12, 1),
            proveedor = "Aguas de Alicante",
            registradoPorId = 2L
        ),
        Gasto(
            id = 2L,
            concepto = "Limpieza mensual de portal y escaleras",
            categoria = CategoriaGasto.LIMPIEZA,
            tipo = TipoGasto.ORDINARIO,
            importe = BigDecimal("194.25"),
            fecha = LocalDate.of(2026, 12, 3),
            proveedor = "Clean S.L.",
            registradoPorId = 2L
        ),
        Gasto(
            id = 3L,
            concepto = "Reparación motor del ascensor",
            categoria = CategoriaGasto.ASCENSOR,
            tipo = TipoGasto.DERRAMA,
            importe = BigDecimal("122.10"),
            fecha = LocalDate.of(2026, 12, 5),
            proveedor = "Otis Mantenimiento",
            registradoPorId = 2L
        ),
        Gasto(
            id = 4L,
            concepto = "Seguro multirriesgo comunitario",
            categoria = CategoriaGasto.SEGURO,
            tipo = TipoGasto.ORDINARIO,
            importe = BigDecimal("83.25"),
            fecha = LocalDate.of(2026, 12, 8),
            proveedor = "Seguros Levante",
            registradoPorId = 2L
        )
    )

    /**
     * TODO: Sustituir por la lista del mock de avisos cuando esté disponible.
     */
    private fun crearAvisosEjemplo(): List<Aviso> {
        val ahora = LocalDateTime.now()
        return listOf(
            Aviso(
                id = 1,
                idCreador = 1,
                titulo = "Corte temporal de agua por mantenimiento",
                contenido = "Se realizarán ajustes en la bomba general hoy de 10:00 a 12:00 h afectando a las viviendas del portal. Rogamos disculpen las molestias.",
                tipo = TipoAviso.Aviso,
                destacado = true,
                destinos = listOf(Destino(Alcance.Comunidad, null)),
                fechaCreacion = ahora.withHour(9).withMinute(15)
            ),
            Aviso(
                id = 2,
                idCreador = 1,
                titulo = "Convocatoria Junta General Ordinaria",
                contenido = "Próximo martes a las 19:30 h en la sala comunitaria. Disponible el orden del día y la delegación de voto.",
                tipo = TipoAviso.Comunicado,
                destacado = false,
                adjuntos = listOf("Orden_del_Dia_Dic2026.pdf"),
                destinos = listOf(Destino(Alcance.Comunidad, null)),
                fechaCreacion = ahora.minusDays(1)
            ),
            Aviso(
                id = 3,
                idCreador = 2,
                titulo = "Recordatorio cierre de cuotas de diciembre",
                contenido = "Recuerda revisar tus recibos ordinarios y derramas antes de la fecha límite para mantener tu vivienda al corriente.",
                tipo = TipoAviso.RecordatorioPago,
                destacado = false,
                destinos = listOf(Destino(Alcance.Comunidad, null)),
                fechaCreacion = ahora.minusDays(2)
            ),
            Aviso(
                id = 4,
                idCreador = 2,
                titulo = "Reparación de la puerta del garaje finalizada",
                contenido = "El motor del acceso principal ha sido sustituido y funciona con normalidad mediante el mando.",
                tipo = TipoAviso.Aviso,
                destacado = false,
                destinos = listOf(Destino(Alcance.Comunidad, null)),
                fechaCreacion = ahora.minusDays(3)
            )
        )
    }
}

// ---------- Lógica que antes estaba en models/ ----------
// Los modelos solo llevan datos, así que estos cálculos se hacen aquí.

// Mes y año del gasto, para agrupar
private val Gasto.mesAnio: YearMonth
    get() = YearMonth.from(fecha)

// Estado actualizado comprobando si ya ha pasado la fecha límite
private fun DetalleGasto.estadoActual(hoy: LocalDate): EstadoPago =
    if (estado == EstadoPago.PENDIENTE && hoy.isAfter(fechaLimite)) {
        EstadoPago.VENCIDO
    } else {
        estado
    }

private fun DetalleGasto.estaPagado(hoy: LocalDate): Boolean =
    estadoActual(hoy) == EstadoPago.PAGADO

private fun DetalleGasto.calcularImportePendiente(hoy: LocalDate): BigDecimal =
    if (estaPagado(hoy)) {
        BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP)
    } else {
        importe.setScale(2, RoundingMode.HALF_UP)
    }

// Devuelve una copia marcada como pagada
private fun DetalleGasto.marcarComoPagado(
    metodo: MetodoPago,
    nota: String? = null,
    fecha: LocalDate = LocalDate.now()
): DetalleGasto = copy(
    estado = EstadoPago.PAGADO,
    metodoPago = metodo,
    fechaPago = fecha,
    observaciones = nota?.trim()?.takeIf { it.isNotEmpty() } ?: observaciones
)
