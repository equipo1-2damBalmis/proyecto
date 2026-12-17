using System.Text.Json.Serialization;

namespace Comunify.Desktop.Models
{
    /// <summary>
    /// ORDINARIO: factura mensual normal. DERRAMA: gasto extraordinario.
    /// </summary>
    [JsonConverter(typeof(JsonStringEnumConverter))]
    public enum TipoGasto
    {
        ORDINARIO,
        DERRAMA
    }
}
