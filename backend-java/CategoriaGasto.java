package com.balmistech.comunify.model;

/**
 * Concepto por el que se desglosa un gasto de la comunidad.
 * Los nombres (LUZ, AGUA...) son los que viajan en el JSON: iguales en Java, C# y Kotlin.
 */
public enum CategoriaGasto {
    LUZ("Luz"),
    AGUA("Agua"),
    LIMPIEZA("Limpieza"),
    ASCENSOR("Ascensor"),
    JARDINERIA("Jardinería"),
    PISCINA("Piscina"),
    MANTENIMIENTO("Mantenimiento"),
    REPARACION("Reparación"),
    SEGURO("Seguro"),
    ADMINISTRACION("Administración"),
    OTROS("Otros");

    private final String nombreVisible;

    CategoriaGasto(String nombreVisible) {
        this.nombreVisible = nombreVisible;
    }

    public String getNombreVisible() {
        return nombreVisible;
    }
}
