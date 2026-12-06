using System;
using System.Text.Json.Serialization;

namespace Comunify.Desktop.Models
{
    /// <summary>
    /// Gasto de la comunidad (una factura o una derrama).
    /// Es el gasto TOTAL; lo que paga cada vivienda se calcula en Cuota.
    /// Los nombres JSON coinciden con la API Java (camelCase).
    /// </summary>
    public class Gasto
    {
        private string _concepto = string.Empty;
        private decimal _importe;

        [JsonPropertyName("id")]
        public long? Id { get; set; }

        /// <summary>Título corto, p. ej. "Factura luz zonas comunes".</summary>
        [JsonPropertyName("concepto")]
        public string Concepto
        {
            get => _concepto;
            set
            {
                if (string.IsNullOrWhiteSpace(value))
                    throw new ArgumentException("El concepto no puede estar vacío");
                _concepto = value.Trim();
            }
        }

        [JsonPropertyName("descripcion")]
        public string? Descripcion { get; set; }

        [JsonPropertyName("categoria")]
        public CategoriaGasto Categoria { get; set; }

        [JsonPropertyName("tipo")]
        public TipoGasto Tipo { get; set; } = TipoGasto.ORDINARIO;

        /// <summary>Importe total en euros (decimal para no perder céntimos).</summary>
        [JsonPropertyName("importe")]
        public decimal Importe
        {
            get => _importe;
            set
            {
                if (value <= 0)
                    throw new ArgumentException("El importe debe ser mayor que 0");
                _importe = Math.Round(value, 2, MidpointRounding.AwayFromZero);
            }
        }

        /// <summary>Fecha de la factura (sin hora). Sirve para agrupar por meses.</summary>
        [JsonPropertyName("fecha")]
        public DateOnly Fecha { get; set; }

        [JsonPropertyName("proveedor")]
        public string? Proveedor { get; set; }

        [JsonPropertyName("numeroFactura")]
        public string? NumeroFactura { get; set; }

        /// <summary>Ruta o URL del PDF/imagen de la factura (opcional).</summary>
        [JsonPropertyName("urlFactura")]
        public string? UrlFactura { get; set; }

        /// <summary>Id del administrador que lo registró.</summary>
        [JsonPropertyName("registradoPorId")]
        public long? RegistradoPorId { get; set; }

        /// <summary>Lo pone la API al guardar.</summary>
        [JsonPropertyName("fechaRegistro")]
        public DateTime? FechaRegistro { get; set; }

        // ---------- Propiedades calculadas (no se envían a la API) ----------

        [JsonIgnore]
        public bool EsDerrama => Tipo == TipoGasto.DERRAMA;

        [JsonIgnore]
        public string CategoriaVisible => Categoria.NombreVisible();

        [JsonIgnore]
        public string ImporteFormateado => Importe.ToString("C2", new System.Globalization.CultureInfo("es-ES"));

        // ---------- Constructores ----------

        /// <summary>Constructor vacío para System.Text.Json y los formularios.</summary>
        public Gasto() { }

        public Gasto(string concepto, CategoriaGasto categoria, decimal importe, DateOnly fecha,
                     TipoGasto tipo = TipoGasto.ORDINARIO, string? descripcion = null,
                     string? proveedor = null, string? numeroFactura = null,
                     string? urlFactura = null, long? registradoPorId = null)
        {
            Concepto = concepto;
            Categoria = categoria;
            Importe = importe;
            Fecha = fecha;
            Tipo = tipo;
            Descripcion = descripcion;
            Proveedor = proveedor;
            NumeroFactura = numeroFactura;
            UrlFactura = urlFactura;
            RegistradoPorId = registradoPorId;
        }

        public override bool Equals(object? obj) =>
            obj is Gasto otro && Id != null && Id == otro.Id;

        public override int GetHashCode() => Id?.GetHashCode() ?? base.GetHashCode();

        public override string ToString() =>
            $"Gasto {{ Id={Id}, Concepto='{Concepto}', Categoria={Categoria}, Tipo={Tipo}, Importe={Importe}, Fecha={Fecha:yyyy-MM-dd} }}";
    }
}
