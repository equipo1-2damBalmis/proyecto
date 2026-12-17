using Comunify.Models;

namespace Comunify.Mocks;

public static class DetalleGastoMock
{
    public static List<DetalleGasto> ObtenerLista() =>
    [
        new DetalleGasto(
            id: 1, usuarioId: 1, gastoId: 1, importe: 45.50m,
            estado: EstadoPago.PAGADO,
            fechaLimite: new DateOnly(2026, 12, 10),
            fechaPago: new DateOnly(2026, 12, 2),
            metodoPago: MetodoPago.TARJETA,
            observaciones: "Pago domiciliado"
        ),
        new DetalleGasto(
            id: 2, usuarioId: 1, gastoId: 2, importe: 32.00m,
            estado: EstadoPago.PENDIENTE,
            fechaLimite: new DateOnly(2026, 12, 20),
            fechaPago: null,
            metodoPago: null,
            observaciones: null
        ),
        new DetalleGasto(
            id: 3, usuarioId: 2, gastoId: 1, importe: 45.50m,
            estado: EstadoPago.VENCIDO,
            fechaLimite: new DateOnly(2026, 11, 30),
            fechaPago: null,
            metodoPago: null,
            observaciones: "Pendiente de aviso"
        ),
        new DetalleGasto(
            id: 4, usuarioId: 2, gastoId: 2, importe: 32.00m,
            estado: EstadoPago.PAGADO,
            fechaLimite: new DateOnly(2026, 12, 10),
            fechaPago: new DateOnly(2026, 12, 4),
            metodoPago: MetodoPago.EFECTIVO,
            observaciones: "Entregado en mano al presidente"
        ),
        new DetalleGasto(
            id: 5, usuarioId: 3, gastoId: 3, importe: 150.00m,
            estado: EstadoPago.PENDIENTE,
            fechaLimite: new DateOnly(2026, 12, 28),
            fechaPago: null,
            metodoPago: null,
            observaciones: "Derrama aprobada en junta"
        )
    ];
}