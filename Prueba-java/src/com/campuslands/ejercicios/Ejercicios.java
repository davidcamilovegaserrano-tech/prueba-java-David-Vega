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
        // LinkedHashMap conserva el orden en que aparecen las palabras
        Map<String, Integer> conteo = new LinkedHashMap<>();
        if (texto == null || texto.isBlank()) {
            return conteo;
        }

        // Se separa por cualquier cosa que no sea letra o número (espacios, comas, puntos...)
        String[] palabras = texto.toLowerCase().trim().split("[^\\p{L}\\p{N}]+");

        for (String palabra : palabras) {
            if (palabra.isEmpty()) {
                continue;
            }
            conteo.put(palabra, conteo.getOrDefault(palabra, 0) + 1);
        }
        return conteo;
    }

}
