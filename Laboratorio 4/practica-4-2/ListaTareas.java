import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListaTareas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<String> tareas = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            System.out.print("Escribe la tarea " + (i + 1) + ": ");
            tareas.add(scanner.nextLine().trim());
        }

        System.out.println("\nTareas:");
        for (int i = 0; i < tareas.size(); i++)
            System.out.println((i + 1) + ". " + tareas.get(i));
        System.out.println("Cantidad: " + tareas.size());

        System.out.print("¿Qué tarea deseas buscar/eliminar?: ");
        String buscada = scanner.nextLine().trim();
        if (tareas.contains(buscada)) {
            System.out.println("La tarea existe.");
            tareas.remove(buscada);
            System.out.println("Tarea eliminada.");
        } else {
            System.out.println("La tarea no está registrada.");
        }
        System.out.println("Lista actualizada: " + tareas);
        scanner.close();
    }
}
