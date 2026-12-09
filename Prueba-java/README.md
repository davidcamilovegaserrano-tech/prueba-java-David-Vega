# Prueba práctica Java (nivel básico)

Solución de la Parte 1 (ejercicios de lógica) y la Parte 2(mini proyecto: inventario de una tienda).
La Parte 3 era opcional y no se desarrolló.

## Cómo compilar y ejecutar

Desde la carpeta del proyecto:

```bash
# Compilar
javac -encoding UTF-8 -d out $(find src -name "*.java")

# Parte 1
java -cp out com.campuslands.ejercicios.Ejercicios

# Parte 2
java -cp out com.campuslands.tienda.Main
```

En Windows (PowerShell), para compilar:

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
```

También se puede abrir la carpeta en IntelliJ / VS Code / NetBeans marcando `src` como carpeta de código fuente.

## Parte 1 – Ejercicios de lógica

Todos están en la clase `Ejercicios` como métodos estáticos, y el `main` los prueba con los datos del enunciado:

| Ejercicio | Método | Resultado con los datos de ejemplo |
|---|---|---|
| 1.1 Estadísticas | `estadisticas(int[])` | `Mayor: 10 \| Menor: 2 \| Promedio: 6.40 \| Pares: 3` |
| 1.2 Palíndromo | `esPalindromo(String)` | `true` / `false` |
| 1.3 Contador de palabras | `contarPalabras(String)` | `{el=2, perro=1, y=1, gato=1}` |
| 1.4 Eliminar duplicados | `eliminarDuplicados(int[])` | `[3, 1, 2, 5]` |
| 1.5 Validar contraseña | `validarContrasena(String)` | `No válida: falta una letra mayúscula` / `Válida` |

Decisiones:
- **1.1** se recorre el arreglo una sola vez con un `for`, sin streams ni `Arrays.sort`.
- **1.2** se quitan los espacios, se pasa a minúsculas y se comparan los extremos con dos índices.
- **1.3** se usa `LinkedHashMap` para que las palabras salgan en el orden en que aparecen. Se separa por cualquier carácter que no sea letra o número, así la puntuación no se cuenta como parte de la palabra.
- **1.4** se usa `LinkedHashSet`, que no admite repetidos y conserva el orden de inserción.
- **1.5** si la contraseña falla varias reglas, se muestran todas (separadas por coma).