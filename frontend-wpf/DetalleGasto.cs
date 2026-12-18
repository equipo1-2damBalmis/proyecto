using System.Text.Json.Serialization;

namespace Comunify.Models;

public class DetalleGasto
{
    [JsonPropertyName("id")]
    public long? Id { get; set; }

    [JsonPropertyName("usuarioId")]
    public long UsuarioId { get; set; }

    [JsonPropertyName("gastoId")]
    public long GastoId { get; set; }

    [JsonPropertyName("importe")]
    public decimal Importe { get; set; }

    [JsonPropertyName("estado")]
    public EstadoPago Estado { get; set; } = EstadoPago.PENDIENTE;

    [JsonPropertyName("fechaLimite")]
    public DateOnly FechaLimite { get; set; }

    [JsonPropertyName("fechaPago")]
    public DateOnly? FechaPago { get; set; }

    [JsonPropertyName("metodoPago")]
    public MetodoPago? MetodoPago { get; set; }

    [JsonPropertyName("observaciones")]
    public string? Observaciones { get; set; }

    [JsonPropertyName("fechaRegistro")]
    public DateTime FechaRegistro { get; set; } = DateTime.Now;

    // Constructor vacío obligatorio para deserialización JSON
    public DetalleGasto() { }

    // Constructor principal (nace PENDIENTE)
    public DetalleGasto(long usuarioId, long gastoId, decimal importe, DateOnly fechaLimite)
    {
        UsuarioId = usuarioId;
        GastoId = gastoId;
        Importe = importe;
        FechaLimite = fechaLimite;
    }

    // Constructor completo
    public DetalleGasto(long? id, long usuarioId, long gastoId, decimal importe, EstadoPago estado,
                        DateOnly fechaLimite, DateOnly? fechaPago, MetodoPago? metodoPago,
                        string? observaciones, DateTime? fechaRegistro = null)
    {
        Id = id;
        UsuarioId = usuarioId;
        GastoId = gastoId;
        Importe = importe;
        Estado = estado;
        FechaLimite = fechaLimite;
        FechaPago = fechaPago;
        MetodoPago = metodoPago;
        Observaciones = observaciones;
        FechaRegistro = fechaRegistro ?? DateTime.Now;
    }

    public override bool Equals(object? obj) =>
        obj is DetalleGasto otro && Id.HasValue && Id == otro.Id;

    public override int GetHashCode() => Id?.GetHashCode() ?? 0;

    public override string ToString() =>
        $"DetalleGasto{{id={Id}, usuarioId={UsuarioId}, gastoId={GastoId}, importe={Importe:F2}, estado={Estado}, fechaLimite={FechaLimite}}}";
}
