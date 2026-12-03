using System;
using System.Collections.Generic;

// ============================================================
// Aviso - clase de dominio de Comunify (Sprint 2)
// Autor: Gor Ghazaryan
// Versión original en C#. Las versiones de Kotlin y Java están
// en docs/class/kotlin/Aviso.kt y docs/class/java/Aviso.java.
//
// Los nombres de los enums se escriben igual en los tres lenguajes
// (Comunidad, Bloque...) para que los JSON de prueba sirvan para todos.
// ============================================================

// Tipo de aviso (PROYECTO.md: avisos, comunicados y recordatorios de pago)
public enum TipoAviso
{
    Aviso,
    Comunicado,
    RecordatorioPago
}

// Nivel al que va dirigido un aviso
public enum Alcance
{
    Comunidad,  // todos los vecinos
    Bloque,     // los vecinos de un bloque
    Vivienda    // los vecinos de un piso concreto
}

// Un destino del aviso: a qué nivel va y a cuál.
// IdDestino es null cuando el alcance es Comunidad.
public class Destino
{
    public Alcance Alcance { get; set; }
    public int? IdDestino { get; set; }
}

public class Aviso
{
    public int Id { get; set; }                     // lo genera la base de datos
    public int IdCreador { get; set; }              // id del usuario que lo publica
    public string Titulo { get; set; } = "";
    public string Contenido { get; set; } = "";
    public TipoAviso Tipo { get; set; }
    public bool Destacado { get; set; }             // se muestra en el Panel de Inicio
    public List<string> Adjuntos { get; set; } = new();  // URLs de los archivos adjuntos

    // DESTINOS - por defecto el aviso va a TODOS los vecinos (Comunidad).
    // Un aviso puede ir a varios sitios a la vez (p. ej. bloques 3 y 4).
    //
    // CUIDADO al limitar los destinos:
    //   Destinos = new() { ...Bloque 3... }   -> SUSTITUYE la lista: solo bloque 3   (correcto)
    //   Destinos = { ...Bloque 3... }         -> AÑADE a la lista: Comunidad + bloque 3,
    //                                            le llegaría a todos                  (incorrecto)
    //   aviso.Destinos.Add(...)               -> también AÑADE: lo mismo que el anterior
    public List<Destino> Destinos { get; set; } = new()
    {
        new Destino { Alcance = Alcance.Comunidad, IdDestino = null }
    };

    public DateTime FechaCreacion { get; set; } = DateTime.Now;  // se rellena al crear el aviso
    public DateTime? FechaExpiracion { get; set; }               // null = no caduca
}

// Ejemplo: aviso solo para los bloques 3 y 4
//
// var aviso = new Aviso
// {
//     IdCreador = 1,
//     Titulo = "Corte de agua",
//     Contenido = "El jueves de 9:00 a 13:00 no habrá agua.",
//     Tipo = TipoAviso.Aviso,
//     Destacado = true,
//     Destinos = new() { new Destino { Alcance = Alcance.Bloque, IdDestino = 3 },
//                        new Destino { Alcance = Alcance.Bloque, IdDestino = 4 } },
//     FechaExpiracion = new DateTime(2026, 12, 4, 13, 0, 0)
// };
//
// Filtrar los avisos que ve un vecino (como un WHERE de SQL):
//
// avisos.Where(a => a.Destinos.Any(d =>
//        d.Alcance == Alcance.Comunidad
//     || (d.Alcance == Alcance.Bloque   && d.IdDestino == vecino.IdBloque)
//     || (d.Alcance == Alcance.Vivienda && d.IdDestino == vecino.IdVivienda)));
