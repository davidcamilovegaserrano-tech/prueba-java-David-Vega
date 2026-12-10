package com.campuslands.tienda.service;

import com.campuslands.tienda.exception.ProductoNoEncontradoException;
import com.campuslands.tienda.exception.StockInsuficienteException;
import com.campuslands.tienda.model.detalleventa;
import com.campuslands.tienda.model.producto;
import com.campuslands.tienda.model.Venta;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class VentaService {

    private final InventarioService inventario;
    private final List<Venta> ventas = new ArrayList<>();
    private int siguienteNumero = 1;

    public VentaService(InventarioService inventario) {
        this.inventario = inventario;
    }

    public Venta registrarVenta(Map<String, Integer> items)
            throws ProductoNoEncontradoException, StockInsuficienteException {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("La venta debe tener al menos un producto.");
        }

        // 1. Validación (no se modifica nada todavía)
        List<detalleventa> detalles = new ArrayList<>();
        for (Map.Entry<String, Integer> item : items.entrySet()) {
            producto p = inventario.buscarPorCodigo(item.getKey());
            int cantidad = item.getValue() == null ? 0 : item.getValue();
            if (cantidad <= 0) {
                throw new IllegalArgumentException("La cantidad de " + p.getNombre()
                        + " debe ser mayor que 0.");
            }
            if (p.getStock() < cantidad) {
                throw new StockInsuficienteException("Stock insuficiente para " + p.getNombre()
                        + ": se pidieron " + cantidad + " y hay " + p.getStock() + ".");
            }
            detalles.add(new detalleventa(p, cantidad));
        }

        // 2. Todo es válido: se descuenta el stock y se guarda la venta
        for (detalleventa d : detalles) {
            producto p = d.getProducto();
            p.setStock(p.getStock() - d.getCantidad());
        }

        Venta venta = new Venta(siguienteNumero++, detalles);
        ventas.add(venta);
        return venta;
    }

    public List<Venta> listarVentas() {
        return new ArrayList<>(ventas);
    }

    public double totalVendido() {
        double total = 0;
        for (Venta v : ventas) {
            total += v.getTotal();
        }
        return total;
    }
}
