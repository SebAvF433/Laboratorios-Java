package Productos;
public class Main{
    public static void main(String[] args){
        Producto producto = new Producto();

        producto.nombre = "Teclado";
        producto.precio = 79900;
        producto.cantidad = 3;

    /* ------ Segundo Producto ------ */
        Producto segundo = new Producto();

        segundo.nombre = "Mouse";
        segundo.precio = 51000;
        segundo.cantidad = 7;

    /* ------ Tercer Producto ------ */
        Producto tercero = new Producto();

        tercero.nombre = "Monitor";
        tercero.precio = 599900;
        tercero.cantidad = 12;

    /* Total */
    double total = producto.calcularSubtotal() + segundo.calcularSubtotal() + tercero.calcularSubtotal();

/* ========== Recibo de Compra ========== */
        System.out.println("=========================");
        System.out.println("          Recibo         ");
        System.out.println("=========================");
        producto.mostrarDetalle();
        System.out.println("=========================");
        segundo.mostrarDetalle();
        System.out.println("=========================");
        tercero.mostrarDetalle();
        System.out.println("=========================");
        System.out.println("Total: $" + total);
        System.out.println("=========================");

    }  
}

// ¿Cuántas clases definimos?
// Una. La clase de Producto.

// ¿Cuántos objetos creamos?
// Creamos dos objetos: Teclado y Mouse. Mediante el uso de la misma clase: Producto.

// Si cambiamos segundo.cantidad, ¿cambiará también producto.cantidad?
// No cambia, ya que segundo.cantidad tiene su valor definido en su propio atributo.

// ¿Qué ocurre cuando intentas llamar un método sobre una referencia null?
/* La terminal mostrará una excepción en la que no se ejecutará el método nostrarDetalle(). 
   Porque no tiene un objeto que mostrar. 
*/
