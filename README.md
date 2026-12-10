# Prueba práctica Java (nivel básico)

Solución de la Parte 1 (ejercicios de lógica) y la Parte 2(mini proyecto: inventario de una tienda).
La Parte 3 era opcional y no se desarrolló.

## Estructura
src/
└── com/campuslands/
    ├── ejercicios/
    │   └── Ejercicios.java          Parte 1
    └── tienda/                      Parte 2
        ├── Main.java                Carga los datos iniciales y abre el menú
        ├── model/                   Producto, Categoria, DetalleVenta, Venta
        ├── service/                 InventarioService, VentaService
        ├── exception/               ProductoNoEncontradoException, ProductoDuplicadoException,
        │                            StockInsuficienteException
        ├── ui/                      Menu (lectura de datos y opciones)
        └── util/                    Formato (precios como $ 3.500)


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

## Parte 2 – Inventario de una tienda

### ¿Qué colección se usó y por qué?

**Productos → `LinkedHashMap<String, Producto>`** (código → producto) dentro de `InventarioService`.
- Casi todas las operaciones (buscar, actualizar stock, eliminar, vender) se hacen **por código**. Con un `Map` la búsqueda es directa, sin recorrer toda la lista como pasaría con un `List`.
- `containsKey` permite detectar fácilmente un código duplicado.
- Se eligió `LinkedHashMap` (y no `HashMap`) para que los productos se listen **en el orden en que se registraron**.

**Ventas → `ArrayList<Venta>`** dentro de `VentaService`.
- Las ventas solo se agregan y se recorren en orden; no se buscan por una llave, así que una lista es suficiente.

**Items de una venta → `LinkedHashMap<String, Integer>`** (código → cantidad).
- Si el usuario ingresa el mismo producto dos veces, las cantidades se suman (`merge`) en lugar de quedar duplicadas.

### Otras decisiones

- **La venta es "todo o nada"**: `registrarVenta` primero valida todos los productos (que existan, que la cantidad sea positiva y que haya stock). Solo si todo es correcto descuenta el stock. Si algo falla, lanza la excepción y **no se descuenta nada**.
- `DetalleVenta` guarda el **precio al momento de la venta**, para que un cambio de precio posterior no altere ventas ya registradas.
- `Producto`: el código y la categoría no tienen setter (el código es la llave del mapa). Nombre, precio y stock sí tienen setter, con las mismas validaciones del constructor (`IllegalArgumentException`).
- Los códigos se normalizan a mayúsculas, así que `p001` y `P001` son el mismo producto.
- `actualizarStock` recibe una cantidad positiva (suma) o negativa (resta). Si el resultado quedaría negativo, lanza `StockInsuficienteException` y el stock no cambia.
- Las excepciones propias son **checked** (extienden `Exception`), así el compilador obliga a manejarlas en el menú.
- El menú lee **siempre líneas completas** con `Scanner.nextLine()` y las convierte, así nunca se cae por letras donde van números, opciones inexistentes, campos vacíos o códigos que no existen: muestra el mensaje y vuelve al menú.
- El precio acepta `3500`, `3.500` o `3500,50`.
- Eliminar un producto pide confirmación (S/N).
- La opción 9 muestra cada venta con fecha y hora, y al final el total vendido (`totalVendido()`).

### Verificación con los datos precargados

- Opción 10 → `Valor total del inventario: $ 186.400`
- Opción 7 con mínimo 5 → P003 y P005
- Venta de 2 × P001 y 1 × P004 → total `$ 9.800`
- Venta con 10 × P003 (solo hay 3) → error de stock y ningún producto se descuenta

## Pendiente

- Parte 3 (opcional): no se realizó.