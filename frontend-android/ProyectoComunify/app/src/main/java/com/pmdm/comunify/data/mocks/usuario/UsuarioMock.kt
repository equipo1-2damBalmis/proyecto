package com.pmdm.comunify.data.mocks.usuario

import com.pmdm.comunify.models.Usuario
import com.pmdm.comunify.models.Usuario.Rol
import java.time.LocalDate

object UsuarioMock {

    val usuarios: List<Usuario> = listOf(
        Usuario(
            id = 1,
            nombreCompleto = "Laura Martínez Navarro",
            email = "laura.martinez@comunidad.es",
            telefono = "+34 612 345 678",
            vivienda = "1º A",
            rol = Rol.PRESIDENTE,
            activo = true,
            fechaAlta = LocalDate.of(2024, 1, 15)
        ),
        Usuario(
            id = 2,
            nombreCompleto = "Carlos Gómez Ruiz",
            email = "carlos.gomez@comunidad.es",
            telefono = "+34 623 456 789",
            vivienda = "Administración",
            rol = Rol.ADMINISTRADOR,
            activo = true,
            fechaAlta = LocalDate.of(2023, 9, 1)
        ),
        Usuario(
            id = 3,
            nombreCompleto = "Sofía López Pérez",
            email = "sofia.lopez@comunidad.es",
            telefono = "+34 634 567 890",
            vivienda = "2º B",
            rol = Rol.VECINO,
            activo = true,
            fechaAlta = LocalDate.of(2025, 3, 10)
        ),
        Usuario(
            id = 4,
            nombreCompleto = "Javier Torres Gil",
            email = "javier.torres@comunidad.es",
            telefono = null,
            vivienda = "3º C",
            rol = Rol.VECINO,
            activo = false,
            fechaAlta = LocalDate.of(2022, 6, 20)
        )
    )

    fun crearUsuario(
        id: Int = 99,
        nombreCompleto: String = "Vecino de Prueba",
        email: String = "prueba@comunidad.es",
        telefono: String? = "+34 600 111 222",
        vivienda: String? = "4º A",
        rol: Rol = Rol.VECINO,
        activo: Boolean = true,
        fechaAlta: LocalDate = LocalDate.now()
    ): Usuario = Usuario(
        id = id,
        nombreCompleto = nombreCompleto,
        email = email,
        telefono = telefono,
        vivienda = vivienda,
        rol = rol,
        activo = activo,
        fechaAlta = fechaAlta
    )

    fun buscarPorId(id: Int): Usuario? = usuarios.find { it.id == id }

    fun listarActivos(): List<Usuario> = usuarios.filter { it.activo }

}