using System.Text.Json.Serialization;

namespace Comunify.Desktop.Models
{
    /// <summary>
    /// Concepto por el que se desglosa un gasto. Se envía como texto ("LUZ", "AGUA"...)
    /// para que coincida con el JSON de la API Java y la app Android.
    /// </summary>
    [JsonConverter(typeof(JsonStringEnumConverter))]
    public enum CategoriaGasto
    {
        LUZ,
        AGUA,
        LIMPIEZA,
        ASCENSOR,
        JARDINERIA,
        PISCINA,
        MANTENIMIENTO,
        REPARACION,
        SEGURO,
        ADMINISTRACION,
        OTROS
    }

    public static class CategoriaGastoExtensions
    {
        /// <summary>Texto bonito para mostrar en la interfaz (combos, tablas...).</summary>
        public static string NombreVisible(this CategoriaGasto categoria) => categoria switch
        {
            CategoriaGasto.LUZ => "Luz",
            CategoriaGasto.AGUA => "Agua",
            CategoriaGasto.LIMPIEZA => "Limpieza",
            CategoriaGasto.ASCENSOR => "Ascensor",
            CategoriaGasto.JARDINERIA => "Jardinería",
            CategoriaGasto.PISCINA => "Piscina",
            CategoriaGasto.MANTENIMIENTO => "Mantenimiento",
            CategoriaGasto.REPARACION => "Reparación",
            CategoriaGasto.SEGURO => "Seguro",
            CategoriaGasto.ADMINISTRACION => "Administración",
            _ => "Otros"
        };
    }
}
