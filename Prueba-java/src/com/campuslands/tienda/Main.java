package com.campuslands.tienda;

import com.campuslands.tienda.exception.ProductoDuplicadoException;
import com.campuslands.tienda.model.categoria;
import com.campuslands.tienda.model.producto;
import com.campuslands.tienda.service.InventarioService;
import com.campuslands.tienda.service.VentaService;
import com.campuslands.tienda.ui.Menu;


public class Main {

    public static void main(String[] args) {
        InventarioService inventario = new InventarioService();
        VentaService ventas = new VentaService(inventario);

        cargarDatosIniciales(inventario);

        new Menu(inventario, ventas).iniciar();
    }

    private static void cargarDatosIniciales(InventarioService inventario) {
        try {
            inventario.agregarProducto(new producto("P001", "Arroz 500 g", categoria.ALIMENTOS, 3500, 20));
            inventario.agregarProducto(new producto("P002", "Gaseosa 1,5 L", categoria.BEBIDAS, 4200, 12));
            inventario.agregarProducto(new producto("P003", "Cuaderno 100 hojas", categoria.PAPELERIA, 5000, 3));
            inventario.agregarProducto(new producto("P004", "Jabón en barra", categoria.ASEO, 2800, 15));
            inventario.agregarProducto(new producto("P005", "Leche 1 L", categoria.ALIMENTOS, 4500, 2));
        } catch (ProductoDuplicadoException e) {
            System.out.println("Error cargando datos iniciales: " + e.getMessage());
        }
    }
}
