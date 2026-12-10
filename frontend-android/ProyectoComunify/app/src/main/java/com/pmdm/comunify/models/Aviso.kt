package com.pmdm.comunify.models

import java.time.LocalDateTime

// ============================================================
// Aviso - clase de dominio de Comunify (Sprint 2)
// Autor: Gor Ghazaryan
// Transpilada de docs/class/csharp/Aviso.cs.
//
// Los nombres de los enums se escriben igual en los tres lenguajes
// (Comunidad, Bloque...) para que los JSON de prueba sirvan para todos.
// Por eso no van en MAYÚSCULAS como es habitual en Kotlin.
// ============================================================

// Tipo de aviso (PROYECTO.md: avisos, comunicados y recordatorios de pago)
enum class TipoAviso {
    Aviso,
    Comunicado,
    RecordatorioPago
}

// Nivel al que va dirigido un aviso
enum class Alcance {
    Comunidad,  // todos los vecinos
    Bloque,     // los vecinos de un bloque
    Vivienda    // los vecinos de un piso concreto
}

// Un destino del aviso: a qué nivel va y a cuál.
// idDestino es null cuando el alcance es Comunidad.
data class Destino(
    val alcance: Alcance,
    val idDestino: Int? = null
)

data class Aviso(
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

// Ejemplo: aviso solo para los bloques 3 y 4
//
// val aviso = Aviso(
//     idCreador = 1,
//     titulo = "Corte de agua",
//     contenido = "El jueves de 9:00 a 13:00 no habrá agua.",
//     tipo = TipoAviso.Aviso,
//     destacado = true,
//     destinos = listOf(Destino(Alcance.Bloque, 3), Destino(Alcance.Bloque, 4)),
//     fechaExpiracion = LocalDateTime.of(2026, 12, 4, 13, 0)
// )
//
// Filtrar los avisos que ve un vecino (como un WHERE de SQL):
//
// avisos.filter { a -> a.destinos.any { d ->
//        d.alcance == Alcance.Comunidad
//     || (d.alcance == Alcance.Bloque   && d.idDestino == vecino.idBloque)
//     || (d.alcance == Alcance.Vivienda && d.idDestino == vecino.idVivienda) } }
