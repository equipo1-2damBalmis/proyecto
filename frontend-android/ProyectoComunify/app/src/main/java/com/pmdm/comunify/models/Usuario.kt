package com.pmdm.comunify.models

import java.time.LocalDate
data class Usuario(

    val id: Int = 0,

    val nombreCompleto: String = "",

    val email: String = "",

    val telefono: String? = null,

    val vivienda: String? = null,

    val rol: Rol = Rol.VECINO,

    val activo: Boolean = true,

    val fechaAlta: LocalDate = LocalDate.now()
) {
    enum class Rol {
        VECINO,
        PRESIDENTE,
        ADMINISTRADOR
    }
}
