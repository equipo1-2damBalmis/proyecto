package com.balmistech.comunify.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Relación entre un Gasto de la comunidad y el Usuario al que le corresponde pagarlo.
 * Guarda la parte individual del importe, su estado de pago y las fechas de control.
 */
@Entity
@Table(name = "detalles_gasto")
public class DetalleGasto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Id del usuario propietario responsable del pago. */
    @Column(name = "usuario_id", nullable = false)
    private Long usuarioId;

    /** Id del gasto de la comunidad al que pertenece este detalle. */
    @Column(name = "gasto_id", nullable = false)
    private Long gastoId;

    /** Parte del gasto que le corresponde pagar al usuario (en euros). */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal importe;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoPago estado = EstadoPago.PENDIENTE;

    /** Fecha máxima para abonar el importe antes de pasar a VENCIDO. */
    @Column(name = "fecha_limite", nullable = false)
    private LocalDate fechaLimite;

    /** Fecha real en la que se realizó el pago (null mientras no esté pagado). */
    @Column(name = "fecha_pago")
    private LocalDate fechaPago;

    /** Método usado para el pago (null mientras no esté pagado). */
    @Enumerated(EnumType.STRING)
    @Column(name = "metodo_pago", length = 20)
    private MetodoPago metodoPago;

    @Column(length = 500)
    private String observaciones;

    @Column(name = "fecha_registro", nullable = false, updatable = false)
    private LocalDateTime fechaRegistro = LocalDateTime.now();

    /** Constructor vacío obligatorio para JPA y Jackson. */
    public DetalleGasto() {
    }

    /** Constructor principal para emitir un nuevo detalle de gasto (nace PENDIENTE). */
    public DetalleGasto(Long usuarioId, Long gastoId, BigDecimal importe, LocalDate fechaLimite) {
        setUsuarioId(usuarioId);
        setGastoId(gastoId);
        setImporte(importe);
        setFechaLimite(fechaLimite);
    }

    /** Constructor completo (útil para carga de datos o pruebas). */
    public DetalleGasto(Long usuarioId, Long gastoId, BigDecimal importe, EstadoPago estado,
                        LocalDate fechaLimite, LocalDate fechaPago, MetodoPago metodoPago,
                        String observaciones) {
        setUsuarioId(usuarioId);
        setGastoId(gastoId);
        setImporte(importe);
        setEstado(estado);
        setFechaLimite(fechaLimite);
        setFechaPago(fechaPago);
        setMetodoPago(metodoPago);
        setObservaciones(observaciones);
    }

    // ---------- Getters y setters ----------

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public Long getGastoId() { return gastoId; }
    public void setGastoId(Long gastoId) { this.gastoId = gastoId; }

    public BigDecimal getImporte() { return importe; }
    public void setImporte(BigDecimal importe) { this.importe = importe; }

    public EstadoPago getEstado() { return estado; }
    public void setEstado(EstadoPago estado) { this.estado = estado; }

    public LocalDate getFechaLimite() { return fechaLimite; }
    public void setFechaLimite(LocalDate fechaLimite) { this.fechaLimite = fechaLimite; }

    public LocalDate getFechaPago() { return fechaPago; }
    public void setFechaPago(LocalDate fechaPago) { this.fechaPago = fechaPago; }

    public MetodoPago getMetodoPago() { return metodoPago; }
    public void setMetodoPago(MetodoPago metodoPago) { this.metodoPago = metodoPago; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    // ---------- equals / hashCode / toString ----------

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DetalleGasto)) return false;
        DetalleGasto otro = (DetalleGasto) o;
        return id != null && id.equals(otro.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "DetalleGasto{id=" + id + ", usuarioId=" + usuarioId + ", gastoId=" + gastoId
                + ", importe=" + importe + ", estado=" + getEstado()
                + ", fechaLimite=" + fechaLimite + ", fechaPago=" + fechaPago + "}";
    }
}
