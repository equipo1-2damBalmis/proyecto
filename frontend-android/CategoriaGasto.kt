package com.balmistech.comunify.domain.model

/**
 * Concepto por el que se desglosa un gasto.
 * Los nombres (LUZ, AGUA...) coinciden con el JSON de la API Java y la app WPF.
 */
enum class CategoriaGasto(val nombreVisible: String) {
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
    OTROS("Otros")
}
