package com.balmistech.comunify.model;

/**
 * Estado del pago de un detalle de gasto asignado a un usuario.
 * Los nombres (PENDIENTE, PAGADO, VENCIDO) son los que viajan en el JSON.
 */
public enum EstadoPago {
    PENDIENTE("Pendiente"),
    PAGADO("Pagado"),
    VENCIDO("Vencido");

    private final String nombreVisible;

    EstadoPago(String nombreVisible) {
        this.nombreVisible = nombreVisible;
    }

    public String getNombreVisible() {
        return nombreVisible;
    }
}