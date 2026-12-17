package com.pmdm.comunify.ui.features.principal

import com.pmdm.comunify.models.MetodoPago

sealed interface PrincipalEvent {
    data object OnAbrirPago : PrincipalEvent
    data class OnConfirmarPago(val metodoPago: MetodoPago) : PrincipalEvent
    data object OnCerrarDialogoPago : PrincipalEvent

    data object OnAbrirDesglose : PrincipalEvent
    data object OnCerrarDialogoDesglose : PrincipalEvent

    data object OnToggleVerTodosAvisos : PrincipalEvent
    data class OnAvisoClick(val aviso: AvisoUi) : PrincipalEvent

    data object OnLlamarConserje : PrincipalEvent
    data object OnPerfilClick : PrincipalEvent
    data class OnTabSeleccionada(val tab: PrincipalTab) : PrincipalEvent
    data object OnMensajeMostrado : PrincipalEvent
}