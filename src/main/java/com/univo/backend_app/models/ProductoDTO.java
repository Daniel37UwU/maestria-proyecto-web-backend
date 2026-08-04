package com.univo.backend_app.models;

import jakarta.persistence.*;

@Entity
@Table(name = "productos")
public class ProductoDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Agregamos el ID que Neon necesita para la llave primaria

    private String nombre;
    private int stockActual;
    private int stockMinimo;
    private String categoria;
    private double precioVenta;
    private double costoAdquisicion;
    private int unidadesVendidas;

    // Agregamos el Estado mapeado como String en la BD
    @Enumerated(EnumType.STRING)
    private EstadoProducto estado = EstadoProducto.ACTIVO; // Por defecto nace ACTIVO

    // Constructor vacío (Obligatorio para que Spring Boot deserialice el JSON)
    public ProductoDTO() {}

    // Constructor con parámetros
    public ProductoDTO(String nombre, int stockActual, int stockMinimo, String categoria, double precioVenta, double costoAdquisicion, int unidadesVendidas, EstadoProducto estado) {
        this.nombre = nombre;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.categoria = categoria;
        this.precioVenta = precioVenta;
        this.costoAdquisicion = costoAdquisicion;
        this.unidadesVendidas = unidadesVendidas;
        this.estado = (estado != null) ? estado : EstadoProducto.ACTIVO;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getStockActual() { return stockActual; }
    public void setStockActual(int stockActual) { this.stockActual = stockActual; }

    public int getStockMinimo() { return stockMinimo; }
    public void setStockMinimo(int stockMinimo) { this.stockMinimo = stockMinimo; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public double getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(double precioVenta) { this.precioVenta = precioVenta; }

    public double getCostoAdquisicion() { return costoAdquisicion; }
    public void setCostoAdquisicion(double costoAdquisicion) { this.costoAdquisicion = costoAdquisicion; }

    public int getUnidadesVendidas() { return unidadesVendidas; }
    public void setUnidadesVendidas(int unidadesVendidas) { this.unidadesVendidas = unidadesVendidas; }

    public EstadoProducto getEstado() { return estado; }
    public void setEstado(EstadoProducto estado) { this.estado = estado; }
}