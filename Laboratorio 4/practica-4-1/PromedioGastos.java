public class PromedioGastos {
    public static void main(String[] args) {
        double[] gastos = {30000, 45000, 20000, 10000};
        double suma = 0;
        int mayores = 0;

        for (double gasto : gastos) {
            suma += gasto;
            if (gasto > 25000) mayores++;
        }
        
        System.out.println("Total: " + suma);
        System.out.println("Cantidad: " + gastos.length);
        System.out.println("Promedio: " + (suma / gastos.length));
        System.out.println("Mayores que 25000: " + mayores);
    }
}
