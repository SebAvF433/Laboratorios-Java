public class ArreglosBasicos {
    public static void main(String[] args) {
        String[] productos = {"Teclado", "Mouse", "Monitor"};
        System.out.println(productos[0]);
        System.out.println(productos[1]);
        System.out.println(productos[2]);
        System.out.println("Cantidad: " + productos.length);

        productos[1] = "Mouse inalámbrico";
        System.out.println("\nProducto 1: " + productos[1]);

        int[] cantidades = new int[4];
        cantidades[0] = 5;
        cantidades[1] = 8;
        cantidades[2] = 2;
        cantidades[3] = 10;
        System.out.println("\nCantidad en posición 2: " + cantidades[2]);
        System.out.println("Tamaño: " + cantidades.length);
    }
}
