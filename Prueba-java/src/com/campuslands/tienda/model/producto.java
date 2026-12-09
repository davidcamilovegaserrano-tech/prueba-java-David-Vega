package com.campuslands.tienda.model;

import com.campuslands.tienda.util.Formato;

public class producto {

    // El código es la "llave" del producto en el inventario, por eso no se puede cambiar.
    private final String codigo;
    private String nombre;
    private final categoria categoria;
    private double precio;
    private int stock;

    public producto(String codigo, String nombre, categoria categoria, double precio, int stock) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }
        if (categoria == null) {
            throw new IllegalArgumentException("La categoría es obligatoria.");
        }
        this.codigo = codigo.trim().toUpperCase();
        this.categoria = categoria;
        setNombre(nombre);
        setPrecio(precio);
        setStock(stock);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public categoria getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que 0.");
        }
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        this.stock = stock;
    }

    @Override
    public String toString() {
        return String.format("%-6s %-20s %-10s %12s   Stock: %d",
                codigo, nombre, categoria, Formato.moneda(precio), stock);
    }
}