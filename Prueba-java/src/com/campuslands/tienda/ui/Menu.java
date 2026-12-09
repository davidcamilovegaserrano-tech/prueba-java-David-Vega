package com.campuslands.tienda.ui;

import com.campuslands.tienda.exception.ProductoDuplicadoException;
import com.campuslands.tienda.exception.ProductoNoEncontradoException;
import com.campuslands.tienda.exception.StockInsuficienteException;
import com.campuslands.tienda.model.categoria;
import com.campuslands.tienda.model.detalleventa;
import com.campuslands.tienda.model.producto;
import com.campuslands.tienda.model.Venta;
import com.campuslands.tienda.service.InventarioService;
import com.campuslands.tienda.service.VentaService;
import com.campuslands.tienda.util.Formato;

import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Menú de consola. Solo se encarga de leer datos y mostrar resultados;
 * toda la lógica está en los servicios.
 */
public class Menu {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final InventarioService inventario;
    private final VentaService ventas;
    private final Scanner scanner = new Scanner(System.in);

    public Menu(InventarioService inventario, VentaService ventas) {
        this.inventario = inventario;
        this.ventas = ventas;
    }

    public void iniciar() {
        try {
            int opcion;
            do {
                mostrarMenu();
                opcion = leerEntero("Seleccione una opción: ");
                System.out.println();
                ejecutar(opcion);
                System.out.println();
            } while (opcion != 0);
        } catch (NoSuchElementException e) {
            // Se cerró la entrada (por ejemplo, Ctrl+D): se sale sin mostrar errores
            System.out.println();
            System.out.println("Entrada finalizada. Hasta luego.");
        }
    }

    private void mostrarMenu() {
        System.out.println("===== TIENDA - INVENTARIO =====");
        System.out.println(" 1. Registrar producto");
        System.out.println(" 2. Buscar producto por código");
        System.out.println(" 3. Listar productos");
        System.out.println(" 4. Listar productos por categoría");
        System.out.println(" 5. Actualizar stock");
        System.out.println(" 6. Eliminar producto");
        System.out.println(" 7. Productos con stock bajo");
        System.out.println(" 8. Registrar venta");
        System.out.println(" 9. Ver ventas realizadas");
        System.out.println("10. Valor total del inventario");
        System.out.println(" 0. Salir");
    }

    private void ejecutar(int opcion) {
        // Cualquier error esperado se muestra como mensaje y se vuelve al menú
        try {
            switch (opcion) {
                case 1 -> registrarProducto();
                case 2 -> buscarProducto();
                case 3 -> listarProductos();
                case 4 -> listarPorCategoria();
                case 5 -> actualizarStock();
                case 6 -> eliminarProducto();
                case 7 -> stockBajo();
                case 8 -> registrarVenta();
                case 9 -> verVentas();
                case 10 -> valorInventario();
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción no válida. Elija un número del 0 al 10.");
            }
        } catch (ProductoNoEncontradoException | ProductoDuplicadoException
                 | StockInsuficienteException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}