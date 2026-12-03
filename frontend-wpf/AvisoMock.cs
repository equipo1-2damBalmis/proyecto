using System;
using System.Collections.Generic;

// ============================================================
// AvisoMock - clase para los mocks de Aviso (Sprint 2)
// Autor: Gor Ghazaryan
// Mismos atributos que Aviso. Usa los enums TipoAviso y Alcance
// y la clase Destino que están en Aviso.cs (no se repiten aquí
// porque estarían declarados dos veces).
// ============================================================
public class AvisoMock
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
