import java.util.Scanner;

public class MenuSeguro {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;
        while (!salir) {
            System.out.println("\n1. Consultar\n2. Registrar\n0. Salir");
            System.out.print("Opción: ");
            String entrada = scanner.nextLine();
            try {
                int opcion = Integer.parseInt(entrada.trim());
                switch (opcion) {
                    case 1 -> System.out.println("Consulta seleccionada.");
                    case 2 -> System.out.println("Registro seleccionado.");
                    case 0 -> salir = true;
                    default -> System.out.println("La opción no existe.");
                }
            } catch (NumberFormatException e) {
                System.out.println("La opción debe ser numérica.");
            }
        }
        System.out.println("Hasta luego.");
        scanner.close();
    }
}
