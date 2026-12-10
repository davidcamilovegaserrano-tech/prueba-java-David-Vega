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

   

    private void registrarProducto() throws ProductoDuplicadoException {
        System.out.println("--- Registrar producto ---");
        String codigo = leerTexto("Código: ");
        String nombre = leerTexto("Nombre: ");
        categoria categoria = leerCategoria();
        double precio = leerDecimal("Precio: ");
        int stock = leerEntero("Stock: ");

        producto p = new producto(codigo, nombre, categoria, precio, stock);
        inventario.agregarProducto(p);
        System.out.println("Producto registrado correctamente.");
    }

    private void buscarProducto() throws ProductoNoEncontradoException {
        System.out.println("--- Buscar producto ---");
        String codigo = leerTexto("Código: ");
        producto p = inventario.buscarPorCodigo(codigo);
        imprimirEncabezado();
        System.out.println(p);
    }

    private void listarProductos() {
        System.out.println("--- Productos ---");
        imprimirLista(inventario.listarProductos(), "No hay productos registrados.");
    }

    private void listarPorCategoria() {
        System.out.println("--- Productos por categoría ---");
        categoria categoria = leerCategoria();
        imprimirLista(inventario.listarPorCategoria(categoria),
                "No hay productos en la categoría " + categoria + ".");
    }

    private void actualizarStock() throws ProductoNoEncontradoException, StockInsuficienteException {
        System.out.println("--- Actualizar stock ---");
        String codigo = leerTexto("Código: ");
        producto p = inventario.buscarPorCodigo(codigo);
        System.out.println(p.getNombre() + " - stock actual: " + p.getStock());
        int cantidad = leerEntero("Cantidad a sumar (negativo para restar): ");
        inventario.actualizarStock(codigo, cantidad);
        System.out.println("Stock actualizado. Nuevo stock: " + p.getStock());
    }

    private void eliminarProducto() throws ProductoNoEncontradoException {
        System.out.println("--- Eliminar producto ---");
        String codigo = leerTexto("Código: ");
        producto p = inventario.buscarPorCodigo(codigo);
        String respuesta = leerTexto("¿Seguro que desea eliminar \"" + p.getNombre() + "\"? (S/N): ");
        if (respuesta.equalsIgnoreCase("S")) {
            inventario.eliminarProducto(codigo);
            System.out.println("Producto eliminado.");
        } else {
            System.out.println("Operación cancelada.");
        }
    }

    private void stockBajo() {
        System.out.println("--- Productos con stock bajo ---");
        int minimo = leerEntero("Stock mínimo: ");
        imprimirLista(inventario.productosConStockBajo(minimo),
                "Ningún producto tiene stock menor a " + minimo + ".");
    }

    private void registrarVenta() throws ProductoNoEncontradoException, StockInsuficienteException {
        System.out.println("--- Registrar venta ---");
        // LinkedHashMap: conserva el orden en que se agregaron los productos
        Map<String, Integer> items = new LinkedHashMap<>();

        while (true) {
            String codigo = leerTexto("Código del producto (FIN para terminar): ");
            if (codigo.equalsIgnoreCase("FIN")) {
                break;
            }
            producto p;
            try {
                p = inventario.buscarPorCodigo(codigo);
            } catch (ProductoNoEncontradoException e) {
                System.out.println(e.getMessage());
                continue;
            }
            int cantidad = leerEntero("Cantidad: ");
            if (cantidad <= 0) {
                System.out.println("La cantidad debe ser mayor que 0.");
                continue;
            }
            // Si el mismo producto se ingresa dos veces, se suman las cantidades
            items.merge(p.getCodigo(), cantidad, Integer::sum);
        }

        if (items.isEmpty()) {
            System.out.println("Venta cancelada: no se agregaron productos.");
            return;
        }

        Venta venta = ventas.registrarVenta(items);
        System.out.println();
        System.out.println("Venta #" + venta.getNumero() + " registrada");
        imprimirDetalleVenta(venta);
    }

    private void verVentas() {
        System.out.println("--- Ventas realizadas ---");
        List<Venta> lista = ventas.listarVentas();
        if (lista.isEmpty()) {
            System.out.println("Aún no hay ventas registradas.");
            return;
        }
        for (Venta v : lista) {
            System.out.println("Venta #" + v.getNumero() + " - " + v.getFecha().format(FORMATO_FECHA));
            imprimirDetalleVenta(v);
            System.out.println();
        }
        System.out.println("Total vendido: " + Formato.moneda(ventas.totalVendido()));
    }

    private void valorInventario() {
        System.out.println("Valor total del inventario: " + Formato.moneda(inventario.valorTotalInventario()));
    }

    private void imprimirEncabezado() {
        System.out.printf("%-6s %-20s %-10s %12s   %s%n", "CÓDIGO", "NOMBRE", "CATEGORÍA", "PRECIO", "STOCK");
    }

    private void imprimirLista(List<producto> productos, String mensajeVacio) {
        if (productos.isEmpty()) {
            System.out.println(mensajeVacio);
            return;
        }
        imprimirEncabezado();
        for (producto p : productos) {
            System.out.println(p);
        }
    }

    private void imprimirDetalleVenta(Venta venta) {
        for (detalleventa d : venta.getDetalles()) {
            System.out.printf("  %-20s x%-5d %12s%n",
                    d.getProducto().getNombre(), d.getCantidad(), Formato.moneda(d.getSubtotal()));
        }
        System.out.printf("  %-20s  %-5s %12s%n", "TOTAL", "", Formato.moneda(venta.getTotal()));
    }


    private String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El valor no puede estar vacío.");
        }
    }

    private int leerEntero(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Debe escribir un número entero.");
            }
        }
    }

    private double leerDecimal(String mensaje) {
        while (true) {
            // Se aceptan formatos como 3500, 3.500 o 3500,50
            String texto = leerTexto(mensaje).replace("$", "").replace(" ", "");
            if (texto.matches("\\d{1,3}(\\.\\d{3})+(,\\d+)?")) {
                texto = texto.replace(".", "");
            }
            texto = texto.replace(",", ".");
            try {
                return Double.parseDouble(texto);
            } catch (NumberFormatException e) {
                System.out.println("Debe escribir un número válido.");
            }
        }
    }

    private categoria leerCategoria() {
        categoria[] categorias = categoria.values();
        System.out.println("Categorías:");
        for (int i = 0; i < categorias.length; i++) {
            System.out.println("  " + (i + 1) + ". " + categorias[i]);
        }
        while (true) {
            int opcion = leerEntero("Seleccione la categoría: ");
            if (opcion >= 1 && opcion <= categorias.length) {
                return categorias[opcion - 1];
            }
            System.out.println("Categoría no válida. Elija un número del 1 al " + categorias.length + ".");
        }
    }
}