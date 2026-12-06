using System.Text.Json.Serialization;

// TODO: Ajustar el namespace al de tu proyecto de escritorio
namespace Comunify.Models;

[JsonConverter(typeof(JsonStringEnumConverter))]
public enum EstadoPago
{
    PENDIENTE,
    PAGADO,
    VENCIDO
}

public static class EstadoPagoExtensions
{
    public static string GetNombreVisible(this EstadoPago estado) => estado switch
    {
        EstadoPago.PENDIENTE => "Pendiente",
        EstadoPago.PAGADO => "Pagado",
        EstadoPago.VENCIDO => "Vencido",
        _ => estado.ToString()
    };
}