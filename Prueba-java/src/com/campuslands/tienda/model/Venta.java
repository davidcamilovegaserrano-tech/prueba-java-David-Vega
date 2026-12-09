package com.campuslands.tienda.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Venta {

    private final int numero;
    private final LocalDateTime fecha;
    private final List<detalleventa> detalles;

    public Venta(int numero, List<detalleventa> detalles) {
        this.numero = numero;
        this.fecha = LocalDateTime.now();
        this.detalles = new ArrayList<>(detalles);
    }

    public int getNumero() {
        return numero;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public List<detalleventa> getDetalles() {
        return Collections.unmodifiableList(detalles);
    }

    public double getTotal() {
        double total = 0;
        for (detalleventa d : detalles) {
            total += d.getSubtotal();
        }
        return total;
    }
}
