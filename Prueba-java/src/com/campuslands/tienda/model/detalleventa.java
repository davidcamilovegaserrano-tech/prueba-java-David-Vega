package com.campuslands.tienda.model;

public class detalleventa {

    private final producto producto;
    private final int cantidad;
    // Se guarda el precio del momento de la venta: si luego cambia el precio
    // del producto, las ventas anteriores no se alteran.
    private final double precioUnitario;

    public detalleventa(producto producto, int cantidad) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto es obligatorio.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0.");
        }
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = producto.getPrecio();
    }

    public producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public double getSubtotal() {
        return precioUnitario * cantidad;
    }
}
