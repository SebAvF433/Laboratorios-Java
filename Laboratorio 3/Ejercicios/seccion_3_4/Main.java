import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Titular: ");
        String nombre = scanner.nextLine();

        CuentaPuntos cuenta = new CuentaPuntos(nombre);
        System.out.println("Puntos iniciales: " + cuenta.getPuntos());

        System.out.print("1ra cantidad a registrar: ");
        int cantidad = scanner.nextInt();

        System.out.print("2ra cantidad a registrar: ");
        int cantidad2 = scanner.nextInt();

        boolean aceptado = cuenta.sumarPuntos(cantidad);
        boolean aceptado2 = cuenta.sumarPuntos(cantidad2);

        if (aceptado == true && aceptado2 == true) {
            System.out.println("Operación registrada.");
        } else {
            System.out.println("La cantidad debe ser positiva.");
        }
        
        System.out.println("Titular: " + cuenta.getTitular());
        System.out.println("Puntos: " + cuenta.getPuntos());

        scanner.close();
    }
}