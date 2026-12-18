package com.pmdm.comunify.models

import java.time.LocalDate

// En Android se han quitado las anotaciones JPA (@Entity, @Column...) de jakarta.persistence:
// son del backend Java y en Android no compilan. Los campos son los mismos.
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
