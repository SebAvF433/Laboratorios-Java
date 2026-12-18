# Mi Billetera Java 2.0

Aplicación de consola desarrollada con Java 21. Permite registrar ingresos y gastos, consultar el historial, filtrar movimientos y generar reportes por categoría.

## Archivos

- `Movimiento.java`: representa un movimiento inmutable y valida sus datos.
- `Billetera.java`: administra saldo, contadores, acumulados e historial por instancia.
- `Main.java`: controla el menú, las entradas y la presentación.
- `PruebaBilletera.java`: ejecuta comprobaciones básicas de reglas y aislamiento.

## Colecciones utilizadas

- `ArrayList<Movimiento>` conserva el historial en orden de registro.
- `HashSet<String>` obtiene categorías únicas.
- `HashMap<String, Double>` acumula los gastos por categoría.

## Compilar y ejecutar

Desde esta carpeta:

```bash
javac Movimiento.java Billetera.java Main.java
java Main
```

Para ejecutar las pruebas:

```bash
javac Movimiento.java Billetera.java PruebaBilletera.java
java PruebaBilletera
```

No requiere Maven, Spring Boot, bases de datos ni bibliotecas externas.

## Pruebas realizadas

`PruebaBilletera.java` comprueba el saldo inicial, historial vacío, ingresos y gastos válidos, rechazo de operaciones inválidas, independencia entre billeteras y protección de la lista interna mediante una copia.

Los datos se conservan únicamente durante la ejecución del programa.
