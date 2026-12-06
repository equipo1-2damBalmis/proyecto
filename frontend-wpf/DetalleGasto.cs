using System.Text.Json.Serialization;

namespace Comunify.Models;

public class DetalleGasto
{
    private decimal _importe;
    private EstadoPago _estado = EstadoPago.PENDIENTE;
    private string? _observaciones;

    [JsonPropertyName("id")]
    public long? Id { get; set; }

    [JsonPropertyName("usuarioId")]
    public long UsuarioId { get; set; }

    [JsonPropertyName("gastoId")]
    public long GastoId { get; set; }

    [JsonPropertyName("importe")]
    public decimal Importe
    {
        get => _importe;
        set
        {
            if (value <= 0)
                throw new ArgumentException("El importe debe ser mayor que 0", nameof(value));
            _importe = decimal.Round(value, 2, MidpointRounding.AwayFromZero);
        }
    }

    [JsonPropertyName("estado")]
    public EstadoPago Estado
    {
        get
        {
            ActualizarEstado();
            return _estado;
        }
        set => _estado = value;
    }

    [JsonPropertyName("fechaLimite")]
    public DateOnly FechaLimite { get; set; }

    [JsonPropertyName("fechaPago")]
    public DateOnly? FechaPago { get; set; }

    [JsonPropertyName("metodoPago")]
    public MetodoPago? MetodoPago { get; set; }

    [JsonPropertyName("observaciones")]
    public string? Observaciones
    {
        get => _observaciones;
        set => _observaciones = value?.Trim();
    }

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
        _estado = EstadoPago.PENDIENTE;
        ActualizarEstado();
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
        _estado = estado;
        FechaLimite = fechaLimite;
        FechaPago = fechaPago;
        MetodoPago = metodoPago;
        Observaciones = observaciones;
        FechaRegistro = fechaRegistro ?? DateTime.Now;
    }

    // ---------- Lógica de negocio ----------

    public void ActualizarEstado()
    {
        if (_estado == EstadoPago.PENDIENTE && DateOnly.FromDateTime(DateTime.Today) > FechaLimite)
        {
            _estado = EstadoPago.VENCIDO;
        }
    }

    public void MarcarComoPagado(MetodoPago metodo, string? nota = null)
    {
        MetodoPago = metodo;
        _estado = EstadoPago.PAGADO;
        FechaPago = DateOnly.FromDateTime(DateTime.Today);
        if (!string.IsNullOrWhiteSpace(nota))
        {
            Observaciones = nota.Trim();
        }
    }

    public decimal CalcularImportePendiente() =>
        Estado == EstadoPago.PAGADO ? 0.00m : Importe;

    public bool EstaPagado() => Estado == EstadoPago.PAGADO;

    public override bool Equals(object? obj) =>
        obj is DetalleGasto otro && Id.HasValue && Id == otro.Id;

    public override int GetHashCode() => Id?.GetHashCode() ?? 0;

    public override string ToString() =>
        $"DetalleGasto{{id={Id}, usuarioId={UsuarioId}, gastoId={GastoId}, importe={Importe:F2}, estado={Estado}, fechaLimite={FechaLimite}}}";
}