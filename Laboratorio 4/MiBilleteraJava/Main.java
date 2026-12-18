import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

import movimiento.Movimiento;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Titular de la billetera: ");
        String titular = scanner.nextLine().trim();
        while (titular.isBlank()) {
            System.out.print("El titular es obligatorio. Intenta de nuevo: ");
            titular = scanner.nextLine().trim();
        }
        Billetera billetera = new Billetera(titular);
        boolean salir = false;

        while (!salir) {
            mostrarMenu(billetera);
            Integer opcion = leerEntero(scanner, "Opción: ");
            if (opcion == null) continue;

            switch (opcion) {
                case 1 -> registrarOperacion(scanner, billetera, true);
                case 2 -> registrarOperacion(scanner, billetera, false);
                case 3 -> System.out.println("Saldo disponible: $" + billetera.getSaldo());
                case 4 -> mostrarMovimientos(billetera.getMovimientos());
                case 5 -> filtrarMovimientos(scanner, billetera);
                case 6 -> mostrarCategorias(billetera.getCategorias());
                case 7 -> mostrarResumen(billetera);
                case 0 -> salir = true;
                default -> System.out.println("La opción no existe.");
            }
        }
        System.out.println("Gracias por utilizar Mi Billetera Java.");
        scanner.close();
    }

    private static void mostrarMenu(Billetera b) {
        System.out.println("\n================================");
        System.out.println("       MI BILLETERA JAVA");
        System.out.println("================================");
        System.out.println("Titular: " + b.getTitular());
        System.out.println("Saldo disponible: $" + b.getSaldo());
        System.out.println("\n1. Registrar ingreso");
        System.out.println("2. Registrar gasto");
        System.out.println("3. Consultar saldo");
        System.out.println("4. Mostrar movimientos");
        System.out.println("5. Consultar movimientos por tipo");
        System.out.println("6. Consultar categorías utilizadas");
        System.out.println("7. Resumen financiero");
        System.out.println("0. Salir");
    }

    private static Integer leerEntero(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Debes ingresar una opción numérica.");
            return null;
        }
    }

    private static Double leerMonto(Scanner scanner) {
        System.out.print("Valor: ");
        try {
            double valor = Double.parseDouble(scanner.nextLine().trim());
            if (!Double.isFinite(valor) || valor <= 0) {
                System.out.println("El monto debe ser positivo y finito.");
                return null;
            }
            return valor;
        } catch (NumberFormatException e) {
            System.out.println("Debes escribir un monto numérico.");
            return null;
        }
    }

    private static void registrarOperacion(Scanner scanner, Billetera b, boolean ingreso) {
        System.out.print("Categoría: ");
        String categoria = scanner.nextLine().trim();
        Double valor = leerMonto(scanner);
        if (valor == null) return;
        boolean aceptada = ingreso
            ? b.registrarIngreso(valor, categoria)
            : b.registrarGasto(valor, categoria);
        if (aceptada)
            System.out.println(ingreso ? "Ingreso registrado." : "Gasto registrado.");
        else
            System.out.println("Operación rechazada. Verifica la categoría, el monto y el saldo.");
    }

    private static void mostrarMovimientos(List<Movimiento> movimientos) {
        System.out.println("\n========== HISTORIAL ==========");
        if (movimientos.isEmpty()) {
            System.out.println("Todavía no hay movimientos.");
            return;
        }
        for (int i = 0; i < movimientos.size(); i++)
            System.out.println((i + 1) + ". " + movimientos.get(i));
    }

    private static void filtrarMovimientos(Scanner scanner, Billetera b) {
        System.out.print("Tipo (INGRESO/GASTO): ");
        String tipo = scanner.nextLine().trim().toUpperCase();
        if (!tipo.equals("INGRESO") && !tipo.equals("GASTO")) {
            System.out.println("Tipo no reconocido.");
            return;
        }
        mostrarMovimientos(b.buscarPorTipo(tipo));
    }

    private static void mostrarCategorias(Set<String> categorias) {
        if (categorias.isEmpty()) {
            System.out.println("No hay categorías registradas.");
            return;
        }
        System.out.println("Categorías utilizadas:");
        for (String categoria : categorias) System.out.println("- " + categoria);
    }

    private static void mostrarResumen(Billetera b) {
        System.out.println("\n======= RESUMEN FINANCIERO =======");
        System.out.println("Titular: " + b.getTitular());
        System.out.println("Saldo: $" + b.getSaldo());
        System.out.println("Movimientos: " + b.getCantidadMovimientos());
        System.out.println("Ingresos realizados: " + b.getCantidadIngresos());
        System.out.println("Total ingresado: $" + b.getTotalIngresos());
        System.out.println("Gastos realizados: " + b.getCantidadGastos());
        System.out.println("Total gastado: $" + b.getTotalGastos());
        System.out.println("\nGastos por categoría:");
        Map<String, Double> gastos = b.gastosPorCategoria();
        if (gastos.isEmpty()) System.out.println("No hay gastos registrados.");
        else for (Map.Entry<String, Double> e : gastos.entrySet())
            System.out.println(e.getKey() + ": $" + e.getValue());
    }
}
