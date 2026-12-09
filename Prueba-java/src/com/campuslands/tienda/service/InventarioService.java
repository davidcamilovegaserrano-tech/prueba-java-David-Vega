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

}
