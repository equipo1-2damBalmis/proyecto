package com.balmistech.comunify.mock;

import com.balmistech.comunify.model.DetalleGasto;
import com.balmistech.comunify.model.EstadoPago;
import com.balmistech.comunify.model.MetodoPago;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class DetalleGastoMock {

    private DetalleGastoMock() {
    }

    public static List<DetalleGasto> obtenerLista() {
        List<DetalleGasto> lista = new ArrayList<>();

        DetalleGasto d1 = new DetalleGasto(
                1L, 1L, new BigDecimal("45.50"), EstadoPago.PAGADO,
                LocalDate.of(2026, 12, 10), LocalDate.of(2026, 12, 2),
                MetodoPago.TARJETA, "Pago domiciliado"
        );
        d1.setId(1L);

        DetalleGasto d2 = new DetalleGasto(
                1L, 2L, new BigDecimal("32.00"), EstadoPago.PENDIENTE,
                LocalDate.of(2026, 12, 20), null, null, null
        );
        d2.setId(2L);

        DetalleGasto d3 = new DetalleGasto(
                2L, 1L, new BigDecimal("45.50"), EstadoPago.VENCIDO,
                LocalDate.of(2026, 11, 30), null, null, "Pendiente de aviso"
        );
        d3.setId(3L);

        DetalleGasto d4 = new DetalleGasto(
                2L, 2L, new BigDecimal("32.00"), EstadoPago.PAGADO,
                LocalDate.of(2026, 12, 10), LocalDate.of(2026, 12, 4),
                MetodoPago.EFECTIVO, "Entregado en mano al presidente"
        );
        d4.setId(4L);

        DetalleGasto d5 = new DetalleGasto(
                3L, 3L, new BigDecimal("150.00"), EstadoPago.PENDIENTE,
                LocalDate.of(2026, 12, 28), null, null, "Derrama aprobada en junta"
        );
        d5.setId(5L);

        lista.add(d1);
        lista.add(d2);
        lista.add(d3);
        lista.add(d4);
        lista.add(d5);

        return lista;
    }
}