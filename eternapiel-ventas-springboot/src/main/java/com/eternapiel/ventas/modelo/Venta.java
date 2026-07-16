package com.eternapiel.ventas.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad JPA que representa un registro de la tabla "ventas" de la
 * base de datos lenceria_db (tienda EternaPiel).
 *
 * Al usar Spring Data JPA, esta clase reemplaza el modelo + el DAO
 * manual que se usaron en las evidencias anteriores (EV01/EV02):
 * Spring genera las consultas SQL automaticamente a partir de la
 * interfaz VentaRepository.
 */
@Entity
@Table(name = "ventas")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_venta")
    private Integer idVenta;

    // La fecha la genera MySQL automaticamente (DEFAULT CURRENT_TIMESTAMP),
    // por eso no es insertable ni actualizable desde la aplicacion.
    @Column(name = "fecha_venta", insertable = false, updatable = false)
    private LocalDateTime fechaVenta;

    @NotBlank(message = "El cliente es obligatorio")
    @Column(name = "cliente", nullable = false, length = 100)
    private String cliente;

    @NotBlank(message = "El producto es obligatorio")
    @Column(name = "producto", nullable = false, length = 150)
    private String producto;

    @NotBlank(message = "La categoria es obligatoria")
    @Column(name = "categoria", nullable = false)
    private String categoria;

    @NotBlank(message = "La talla es obligatoria")
    @Column(name = "talla", nullable = false, length = 10)
    private String talla;

    @Column(name = "color", length = 40)
    private String color;

    @Min(value = 1, message = "La cantidad debe ser mayor a 0")
    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    @DecimalMin(value = "0.0", message = "El precio no puede ser negativo")
    @Column(name = "precio_unitario", nullable = false)
    private BigDecimal precioUnitario;

    // Columna calculada por MySQL (cantidad * precio_unitario), de solo lectura.
    @Column(name = "total", insertable = false, updatable = false)
    private BigDecimal total;

    @NotBlank(message = "El metodo de pago es obligatorio")
    @Column(name = "metodo_pago", nullable = false)
    private String metodoPago;

    @Column(name = "vendedor", length = 80)
    private String vendedor;

    public Venta() {
    }

    public Integer getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(Integer idVenta) {
        this.idVenta = idVenta;
    }

    public LocalDateTime getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(LocalDateTime fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getVendedor() {
        return vendedor;
    }

    public void setVendedor(String vendedor) {
        this.vendedor = vendedor;
    }
}
