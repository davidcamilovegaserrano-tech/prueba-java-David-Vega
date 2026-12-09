package com.campuslands.tienda.service;

import com.campuslands.tienda.exception.ProductoDuplicadoException;
import com.campuslands.tienda.exception.ProductoNoEncontradoException;
import com.campuslands.tienda.exception.StockInsuficienteException;
import com.campuslands.tienda.model.categoria;
import com.campuslands.tienda.model.producto;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InventarioService {

    private final Map<String, producto> productos = new LinkedHashMap<>();

    private String normalizar(String codigo) {
        return codigo == null ? "" : codigo.trim().toUpperCase();
    }

    public void agregarProducto(producto p) throws ProductoDuplicadoException {
        if (p == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo.");
        }
        if (productos.containsKey(p.getCodigo())) {
            throw new ProductoDuplicadoException(p.getCodigo());
        }
        productos.put(p.getCodigo(), p);
    }

    public producto buscarPorCodigo(String codigo) throws ProductoNoEncontradoException {
        producto p = productos.get(normalizar(codigo));
        if (p == null) {
            throw new ProductoNoEncontradoException(normalizar(codigo));
        }
        return p;
    }

    public List<producto> listarProductos() {
        return new ArrayList<>(productos.values());
    }

    public List<producto> listarPorCategoria(categoria c) {
        List<producto> resultado = new ArrayList<>();
        for (producto p : productos.values()) {
            if (p.getCategoria() == c) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    /**
     * Suma la cantidad al stock (si es negativa, la resta).
     * Nunca deja el stock en negativo.
     */
    public void actualizarStock(String codigo, int cantidad)
            throws ProductoNoEncontradoException, StockInsuficienteException {
        producto p = buscarPorCodigo(codigo);
        int nuevoStock = p.getStock() + cantidad;
        if (nuevoStock < 0) {
            throw new StockInsuficienteException("No se pueden restar " + (-cantidad)
                    + " unidades de " + p.getNombre() + ": solo hay " + p.getStock() + ".");
        }
        p.setStock(nuevoStock);
    }

    public void eliminarProducto(String codigo) throws ProductoNoEncontradoException {
        producto eliminado = productos.remove(normalizar(codigo));
        if (eliminado == null) {
            throw new ProductoNoEncontradoException(normalizar(codigo));
        }
    }

    public List<producto> productosConStockBajo(int minimo) {
        List<producto> resultado = new ArrayList<>();
        for (producto p : productos.values()) {
            if (p.getStock() < minimo) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public double valorTotalInventario() {
        double total = 0;
        for (producto p : productos.values()) {
            total += p.getPrecio() * p.getStock();
        }
        return total;
    }
}
