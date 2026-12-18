import java.util.Scanner;
public class NotasArreglo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[5];

        double suma = 0;
        double mayor = 0;
        double menor = 5;
        int aprobadas = 0;

        for (int i = 0; i < notas.length; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
            if (notas[i] < 0 || notas[i] > 5){
                System.out.println("Nota no valida. Debe estar entre 0 y 5.");
                i--;
            } else{
                suma += notas[i];
                mayor = Math.max(mayor, notas[i]);
                menor = Math.min(menor, notas[i]);

                if (notas[i] >= 3.0) {
                    aprobadas++;
                }
            }
        }

        System.out.println("\n--- CALIFICACIONES ---");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Posicion " + i + ": " + notas[i]);
        }

        double promedio = suma / notas.length;

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Promedio: " + promedio);
        System.out.println("Nota mayor: " + mayor);
        System.out.println("Nota menor: " + menor);
        System.out.println("Notas aprobadas: " + aprobadas);
        scanner.close();
    }
}
