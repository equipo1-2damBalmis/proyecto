package com.pmdm.comunify.data.mocks.aviso

import com.pmdm.comunify.models.Alcance
import com.pmdm.comunify.models.Destino
import com.pmdm.comunify.models.TipoAviso
import java.time.LocalDateTime

// ============================================================
// AvisoMock - clase para los mocks de Aviso (Sprint 2)
// Autor: Gor Ghazaryan
// Transpilada de frontend-wpf/AvisoMock.cs.
// Mismos atributos y constructor que Aviso. Usa TipoAviso, Alcance
// y Destino de Aviso.kt (no se repiten aquí porque estarían
// declarados dos veces).
// ============================================================
data class AvisoMock(
    val id: Int = 0,                                  // lo genera la base de datos
    val idCreador: Int,                               // id del usuario que lo publica
    val titulo: String = "",
    val contenido: String = "",
    val tipo: TipoAviso = TipoAviso.Aviso,
    val destacado: Boolean = false,                   // se muestra en el Panel de Inicio
    val adjuntos: List<String> = emptyList(),         // URLs de los archivos adjuntos

    // DESTINOS - por defecto el aviso va a TODOS los vecinos (Comunidad).
    // Un aviso puede ir a varios sitios a la vez (p. ej. bloques 3 y 4).
    //
    // CUIDADO al limitar los destinos:
    //   destinos = listOf(...Bloque 3...)            -> SUSTITUYE la lista: solo bloque 3   (correcto)
    //   aviso.copy(destinos = aviso.destinos + ...)  -> AÑADE a la lista: Comunidad + bloque 3,
    //                                                   le llegaría a todos                  (incorrecto)
    val destinos: List<Destino> = listOf(Destino(Alcance.Comunidad, null)),

    val fechaCreacion: LocalDateTime = LocalDateTime.now(),  // se rellena al crear el aviso
    val fechaExpiracion: LocalDateTime? = null               // null = no caduca
)
