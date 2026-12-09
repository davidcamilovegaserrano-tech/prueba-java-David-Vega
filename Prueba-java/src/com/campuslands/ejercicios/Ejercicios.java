package com.campuslands.ejercicios;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;


public class Ejercicios {

    public static String estadisticas(int[] numeros) {
        if (numeros == null || numeros.length == 0) {
            return "El arreglo está vacío";
        }

        int mayor = numeros[0];
        int menor = numeros[0];
        int suma = 0;
        int pares = 0;

        for (int n : numeros) {
            if (n > mayor) {
                mayor = n;
            }
            if (n < menor) {
                menor = n;
            }
            suma += n;
            if (n % 2 == 0) {
                pares++;
            }
        }

        double promedio = (double) suma / numeros.length;

        // Locale.US para que el promedio salga con punto decimal: 6.40
        return String.format(Locale.US, "Mayor: %d | Menor: %d | Promedio: %.2f | Pares: %d",
                mayor, menor, promedio, pares);
    }

    public static boolean esPalindromo(String texto) {
        if (texto == null) {
            return false;
        }

        String limpio = texto.replaceAll("\\s+", "").toLowerCase();

        int izquierda = 0;
        int derecha = limpio.length() - 1;
        while (izquierda < derecha) {
            if (limpio.charAt(izquierda) != limpio.charAt(derecha)) {
                return false;
            }
            izquierda++;
            derecha--;
        }
        return true;
    }


    public static Map<String, Integer> contarPalabras(String texto) {
        Map<String, Integer> conteo = new LinkedHashMap<>();
        if (texto == null || texto.isBlank()) {
            return conteo;
        }

        String[] palabras = texto.toLowerCase().trim().split("[^\\p{L}\\p{N}]+");

        for (String palabra : palabras) {
            if (palabra.isEmpty()) {
                continue;
            }
            conteo.put(palabra, conteo.getOrDefault(palabra, 0) + 1);
        }
        return conteo;
    }

    
    public static int[] eliminarDuplicados(int[] numeros) {
        if (numeros == null) {
            return new int[0];
        }

        // LinkedHashSet no admite repetidos y mantiene el orden de inserción
        Set<Integer> unicos = new LinkedHashSet<>();
        for (int n : numeros) {
            unicos.add(n);
        }

        int[] resultado = new int[unicos.size()];
        int i = 0;
        for (int n : unicos) {
            resultado[i++] = n;
        }
        return resultado;
    }

    //
     public static String validarContrasena(String contrasena) {
        if (contrasena == null) {
            contrasena = "";
        }

        boolean tieneMayuscula = false;
        boolean tieneMinuscula = false;
        boolean tieneNumero = false;

        for (char c : contrasena.toCharArray()) {
            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            } else if (Character.isLowerCase(c)) {
                tieneMinuscula = true;
            } else if (Character.isDigit(c)) {
                tieneNumero = true;
            }
        }

        List<String> errores = new ArrayList<>();
        if (contrasena.length() < 8) {
            errores.add("debe tener mínimo 8 caracteres");
        }
        if (!tieneMayuscula) {
            errores.add("falta una letra mayúscula");
        }
        if (!tieneMinuscula) {
            errores.add("falta una letra minúscula");
        }
        if (!tieneNumero) {
            errores.add("falta un número");
        }

        if (errores.isEmpty()) {
            return "Válida";
        }
        return "No válida: " + String.join(", ", errores);
    }

    public static void main(String[] args) {
        System.out.println("=== 1.1 Estadísticas de un arreglo ===");
        int[] arreglo = {4, 9, 2, 7, 10};
        System.out.println(Arrays.toString(arreglo) + "  ->  " + estadisticas(arreglo));

        System.out.println();
        System.out.println("=== 1.2 Palíndromo ===");
        String[] textos = {"Anita lava la tina", "Java"};
        for (String t : textos) {
            System.out.println("\"" + t + "\"  ->  " + esPalindromo(t));
        }

        System.out.println();
        System.out.println("=== 1.3 Contador de palabras ===");
        String frase = "El perro y el gato";
        System.out.println("\"" + frase + "\"  ->  " + contarPalabras(frase));

        System.out.println();
        System.out.println("=== 1.4 Eliminar duplicados ===");
        int[] conRepetidos = {3, 1, 3, 2, 1, 5};
        System.out.println(Arrays.toString(conRepetidos) + "  ->  "
                + Arrays.toString(eliminarDuplicados(conRepetidos)));

        System.out.println();
        System.out.println("=== 1.5 Validar contraseña ===");
        String[] contrasenas = {"campus2026", "Campus2026"};
        for (String c : contrasenas) {
            System.out.println("\"" + c + "\"  ->  " + validarContrasena(c));
        }
    }
}