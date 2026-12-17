package com.balmistech.comunify.model;

/**
 * Método utilizado para abonar un detalle de gasto.
 * TARJETA agrupa pagos con tarjeta, transferencia o domiciliación bancaria.
 */
public enum MetodoPago {
    EFECTIVO("Efectivo"),
    TARJETA("Tarjeta");

    private final String nombreVisible;

    MetodoPago(String nombreVisible) {
        this.nombreVisible = nombreVisible;
    }

    public String getNombreVisible() {
        return nombreVisible;
    }
}