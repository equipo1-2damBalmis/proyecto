package com.pmdm.comunify.ui.features.principal

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pmdm.comunify.ui.theme.ComunifyCream
import com.pmdm.comunify.ui.theme.ComunifyTheme

@Composable
fun PrincipalScreen(
    viewModel: PrincipalViewModel = viewModel(),
    onNavigateToChats: () -> Unit = {},
    onNavigateToHistorial: () -> Unit = {},
    onNavigateToComunidad: () -> Unit = {},
    onNavigateToPerfil: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.mensajeFeedback) {
        uiState.mensajeFeedback?.let { mensaje ->
            snackbarHostState.showSnackbar(mensaje)
            viewModel.onEvent(PrincipalEvent.OnMensajeMostrado)
        }
    }

    PrincipalContent(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onEvent = { event ->
            when (event) {
                PrincipalEvent.OnPerfilClick -> {
                    viewModel.onEvent(event)
                    onNavigateToPerfil()
                }
                is PrincipalEvent.OnTabSeleccionada -> {
                    viewModel.onEvent(event)
                    when (event.tab) {
                        PrincipalTab.INICIO -> Unit
                        PrincipalTab.CHATS -> onNavigateToChats()
                        PrincipalTab.HISTORIAL -> onNavigateToHistorial()
                        PrincipalTab.COMUNIDAD -> onNavigateToComunidad()
                    }
                }
                else -> viewModel.onEvent(event)
            }
        }
    )
}

@Composable
fun PrincipalContent(
    uiState: PrincipalUiState,
    snackbarHostState: SnackbarHostState,
    onEvent: (PrincipalEvent) -> Unit
) {
    val avisosVisibles = if (uiState.mostrarTodosAvisos) {
        uiState.avisos
    } else {
        uiState.avisos.take(3)
    }

    Scaffold(
        containerColor = ComunifyCream,
        topBar = {
            PrincipalTopBar(
                titulo = uiState.tabSeleccionada.label,
                onPerfilClick = { onEvent(PrincipalEvent.OnPerfilClick) }
            )
        },
        bottomBar = {
            PrincipalBottomBar(
                tabSeleccionada = uiState.tabSeleccionada,
                mensajesSinLeer = uiState.mensajesSinLeer,
                onTabSelected = { onEvent(PrincipalEvent.OnTabSeleccionada(it)) }
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "saludo") {
                SaludoComunidadCard(
                    nombreUsuario = uiState.nombreUsuario,
                    ubicacion = uiState.ubicacionVivienda,
                    totalVecinos = uiState.totalVecinos,
                    presidencia = uiState.presidencia
                )
            }

            item(key = "cuota") {
                val cuota = uiState.cuotaPendiente
                if (cuota != null) {
                    CuotaPendienteCard(
                        cuota = cuota,
                        onPagarClick = { onEvent(PrincipalEvent.OnAbrirPago) },
                        onVerDesgloseClick = { onEvent(PrincipalEvent.OnAbrirDesglose) }
                    )
                } else {
                    EstadoAlCorrienteCard()
                }
            }

            item(key = "gastos") {
                GastosDonutCard(
                    etiquetaPeriodo = uiState.etiquetaPeriodoGastos,
                    totalPorVecino = uiState.totalGastosPorVecino,
                    categorias = uiState.desgloseGastos
                )
            }

            item(key = "tablon_header") {
                Spacer(modifier = Modifier.height(8.dp))
                TablonHeader(
                    nuevosCount = uiState.avisosNuevosCount,
                    totalCount = uiState.avisos.size,
                    mostrandoTodos = uiState.mostrarTodosAvisos,
                    onToggleVerTodos = { onEvent(PrincipalEvent.OnToggleVerTodosAvisos) }
                )
            }

            items(items = avisosVisibles, key = { it.id }) { aviso ->
                AvisoCard(
                    aviso = aviso,
                    onClick = { onEvent(PrincipalEvent.OnAvisoClick(aviso)) }
                )
            }

            uiState.conserje?.let { conserje ->
                item(key = "conserje") {
                    ConserjeCard(
                        conserje = conserje,
                        onLlamarClick = { onEvent(PrincipalEvent.OnLlamarConserje) }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(8.dp)) }
        }
    }

    val cuotaActual = uiState.cuotaPendiente
    if (uiState.mostrarDialogoPago && cuotaActual != null) {
        DialogoConfirmarPago(
            cuota = cuotaActual,
            onDismiss = { onEvent(PrincipalEvent.OnCerrarDialogoPago) },
            onConfirmar = { metodo -> onEvent(PrincipalEvent.OnConfirmarPago(metodo)) }
        )
    }

    if (uiState.mostrarDialogoDesglose && cuotaActual != null) {
        DialogoDesgloseCuota(
            cuota = cuotaActual,
            onDismiss = { onEvent(PrincipalEvent.OnCerrarDialogoDesglose) }
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PrincipalScreenPreview() {
    ComunifyTheme {
        val vm = remember { PrincipalViewModel() }
        val state by vm.uiState.collectAsState()
        PrincipalContent(
            uiState = state,
            snackbarHostState = remember { SnackbarHostState() },
            onEvent = vm::onEvent
        )
    }
}

