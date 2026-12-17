package com.balmistech.comunify.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Gasto de la comunidad (una factura o una derrama).
 * Es el gasto TOTAL de la comunidad; lo que paga cada vivienda se calcula
 * después en la clase Cuota según el coeficiente de la vivienda.
 */
@Entity
@Table(name = "gastos")
public class Gasto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Título corto, p. ej. "Factura luz zonas comunes". */
    @Column(nullable = false, length = 100)
    private String concepto;

    @Column(length = 500)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private CategoriaGasto categoria;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoGasto tipo;

    /** Importe total en euros. BigDecimal para no perder céntimos. */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal importe;

    /** Fecha de la factura. Sirve para agrupar el historial por meses. */
    @Column(nullable = false)
    private LocalDate fecha;

    @Column(length = 100)
    private String proveedor;

    @Column(name = "numero_factura", length = 50)
    private String numeroFactura;

    /** Ruta o URL del PDF/imagen de la factura (opcional). */
    @Column(name = "url_factura", length = 255)
    private String urlFactura;

    /** Id del usuario administrador que lo registró. */
    @Column(name = "registrado_por_id")
    private Long registradoPorId;

    @Column(name = "fecha_registro", nullable = false, updatable = false)
    private LocalDateTime fechaRegistro;

    /** Constructor vacío obligatorio para JPA y Jackson. */
    public Gasto() {
    }

    public Gasto(String concepto, String descripcion, CategoriaGasto categoria, TipoGasto tipo,
                 BigDecimal importe, LocalDate fecha, String proveedor, String numeroFactura,
                 String urlFactura, Long registradoPorId) {
        setConcepto(concepto);
        setDescripcion(descripcion);
        setCategoria(categoria);
        setTipo(tipo);
        setImporte(importe);
        setFecha(fecha);
        setProveedor(proveedor);
        setNumeroFactura(numeroFactura);
        setUrlFactura(urlFactura);
        setRegistradoPorId(registradoPorId);
    }

    @PrePersist
    private void alCrear() {
        if (fechaRegistro == null) {
            fechaRegistro = LocalDateTime.now();
        }
        if (tipo == null) {
            tipo = TipoGasto.ORDINARIO;
        }
    }

    public boolean esDerrama() {
        return tipo == TipoGasto.DERRAMA;
    }

    // ---------- Getters y setters ----------

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getConcepto() { return concepto; }
    public void setConcepto(String concepto) {
        if (concepto == null || concepto.isBlank()) {
            throw new IllegalArgumentException("El concepto no puede estar vacío");
        }
        this.concepto = concepto.trim();
    }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public CategoriaGasto getCategoria() { return categoria; }
    public void setCategoria(CategoriaGasto categoria) {
        this.categoria = Objects.requireNonNull(categoria, "La categoría es obligatoria");
    }

    public TipoGasto getTipo() { return tipo; }
    public void setTipo(TipoGasto tipo) {
        this.tipo = (tipo == null) ? TipoGasto.ORDINARIO : tipo;
    }

    public BigDecimal getImporte() { return importe; }
    public void setImporte(BigDecimal importe) {
        if (importe == null || importe.signum() <= 0) {
            throw new IllegalArgumentException("El importe debe ser mayor que 0");
        }
        this.importe = importe.setScale(2, java.math.RoundingMode.HALF_UP);
    }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) {
        this.fecha = Objects.requireNonNull(fecha, "La fecha es obligatoria");
    }

    public String getProveedor() { return proveedor; }
    public void setProveedor(String proveedor) { this.proveedor = proveedor; }

    public String getNumeroFactura() { return numeroFactura; }
    public void setNumeroFactura(String numeroFactura) { this.numeroFactura = numeroFactura; }

    public String getUrlFactura() { return urlFactura; }
    public void setUrlFactura(String urlFactura) { this.urlFactura = urlFactura; }

    public Long getRegistradoPorId() { return registradoPorId; }
    public void setRegistradoPorId(Long registradoPorId) { this.registradoPorId = registradoPorId; }

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    // ---------- equals / hashCode / toString ----------

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Gasto)) return false;
        Gasto otro = (Gasto) o;
        return id != null && id.equals(otro.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Gasto{id=" + id + ", concepto='" + concepto + "', categoria=" + categoria
                + ", tipo=" + tipo + ", importe=" + importe + ", fecha=" + fecha + "}";
    }
}
