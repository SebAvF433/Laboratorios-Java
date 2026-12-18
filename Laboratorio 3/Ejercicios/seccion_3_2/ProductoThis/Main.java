package ProductoThis;
public class Main {
    public static void main(String[] args) {
        Producto primero = new Producto("Teclado", 85000, 3);
        Producto segundo = new Producto("Mouse", 45000, 7);

        System.out.println("===============================");
        primero.mostrarDetalle();
        System.out.println("Subtotal: $" + primero.calcularSubtotal());
        System.out.println("===============================");
        segundo.mostrarDetalle();
        System.out.println("Subtotal: $" + segundo.calcularSubtotal());
        System.out.println("===============================");
    }
}
// Producto producto = new Producto();

// ¿Por qué ese código ya no funciona?.
/*  El código no funciona porque Producto es llamado como un constructor sin parámetros, 
    cuando en la clase Producto se define un constructor con parámetros.

    Por eso se genera un error de compilación: The constructor Producto() is undefined.
*/