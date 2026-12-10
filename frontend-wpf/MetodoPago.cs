using System.Text.Json.Serialization;

namespace Comunify.Models;

[JsonConverter(typeof(JsonStringEnumConverter))]
public enum MetodoPago
{
    EFECTIVO,
    TARJETA
}

public static class MetodoPagoExtensions
{
    public static string GetNombreVisible(this MetodoPago metodo) => metodo switch
    {
        MetodoPago.EFECTIVO => "Efectivo",
        MetodoPago.TARJETA => "Tarjeta",
        _ => metodo.ToString()
    };
}
