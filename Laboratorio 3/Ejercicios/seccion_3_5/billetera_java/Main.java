package seccion_3_5.billetera_java;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre del titular: ");
        String titular = scanner.nextLine().trim();

        while (titular.isEmpty()) {
            System.out.print(
                "El nombre es obligatorio. Intenta nuevamente: "
            );
            titular = scanner.nextLine().trim();
        }

        Billetera billetera = new Billetera(titular);
        int opcion;
        do{
            mostrarMenu(billetera);
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingrese el monto: $");
                    double valor = scanner.nextDouble();
                    boolean registrado = billetera.registrarIngreso(valor);

                    if (registrado) {
                        System.out.println("Ingreso registrado correctamente.");
                    } else {
                        System.out.println("El ingreso no fue aceptado. El monto debe ser mayor que cero.");
                    }
                }

                case 2 -> {
                    System.out.print("Ingrese el monto: $");
                    double valor = scanner.nextDouble();
                    boolean registrado = billetera.registrarGasto(valor);

                    if (registrado) {
                        System.out.println("Gasto registrado correctamente.");
                    } else if (valor <= 0) {
                        System.out.println("Gasto rechazado. El monto debe ser mayor que cero.");
                    } else {
                        System.out.println("Gasto rechazado. Saldo insuficiente.");
                    }
                }

                case 3 -> {
                    System.out.println("Saldo actual: $" + billetera.getSaldo());
                }

                case 4 -> {
                    System.out.println("================================");
                    System.out.println("       RESUMEN DE BILLETERA");
                    System.out.println("================================");
                    System.out.println("Titular: " + billetera.getTitular());
                    System.out.println("Saldo actual: $" + billetera.getSaldo());
                    System.out.println("Ingresos realizados: " + billetera.getCantidadIngresos());
                    System.out.println("Total ingresado: $" + billetera.getTotalIngresos());
                    System.out.println("Gastos realizados: " + billetera.getCantidadGastos());
                    System.out.println("Total gastado: $" + billetera.getTotalGastos());
                    System.out.println("Balance de operaciones: $" + billetera.getBalanceOperaciones());
                }

                case 0 -> {
                    System.out.println("Programa finalizado.");
                }

                default -> {
                    System.out.println("Opción no válida.");
                }
            }

        } while (opcion != 0);

        scanner.close();
    }

    public static void mostrarMenu(Billetera billetera) {
        System.out.println();
        System.out.println("================================");
        System.out.println("        MI BILLETERA JAVA");
        System.out.println("================================");
        System.out.println("Titular: " + billetera.getTitular());
        System.out.println("Saldo disponible: $" + billetera.getSaldo());
        System.out.println();
        System.out.println("1. Registrar ingreso");
        System.out.println("2. Registrar gasto");
        System.out.println("3. Consultar saldo");
        System.out.println("4. Mostrar resumen");
        System.out.println("0. Salir");
    }
}
