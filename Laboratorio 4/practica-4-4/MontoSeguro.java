import java.util.Scanner;

public class MontoSeguro {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double monto;
        while (true) {
            System.out.print("Monto positivo y finito: ");
            String entrada = scanner.nextLine().trim();
            try {
                monto = Double.parseDouble(entrada);
                if (Double.isFinite(monto) && monto > 0) {
                    System.out.println("Monto aceptado: " + monto);
                    break;
                }
                System.out.println("El monto debe ser positivo y finito.");
            } catch (NumberFormatException e) {
                System.out.println("Debes escribir un número válido.");
            }
        }
        scanner.close();
    }
}
