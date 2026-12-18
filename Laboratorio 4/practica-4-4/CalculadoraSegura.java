import java.util.Scanner;

public class CalculadoraSegura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;
        while (!salir) {
            System.out.println("\n=== CALCULADORA ===");
            System.out.println("1. Suma\n2. Resta\n3. Multiplicación\n4. División\n0. Salir");
            int opcion = leerEntero(scanner, "Opción: ");
            if (opcion == 0) {
                salir = true;
                continue;
            }
            if (opcion < 1 || opcion > 4) {
                System.out.println("Opción inexistente.");
                continue;
            }
            double a = leerDouble(scanner, "Primer número: ");
            double b = leerDouble(scanner, "Segundo número: ");
            switch (opcion) {
                case 1 -> System.out.println("Resultado: " + (a + b));
                case 2 -> System.out.println("Resultado: " + (a - b));
                case 3 -> System.out.println("Resultado: " + (a * b));
                case 4 -> {
                    if (b == 0) System.out.println("No se puede dividir entre cero.");
                    else System.out.println("Resultado: " + (a / b));
                }
            }
        }
        System.out.println("Calculadora finalizada.");
        scanner.close();
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar un entero.");
            }
        }
    }

    private static double leerDouble(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double valor = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(valor)) return valor;
                System.out.println("El número debe ser finito.");
            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar un número válido.");
            }
        }
    }
}
