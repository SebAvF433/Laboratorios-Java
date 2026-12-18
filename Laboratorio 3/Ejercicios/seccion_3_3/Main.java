public class Main {
    public static void main(String[] args) {
        Billetera diego = new Billetera("Diego");
        boolean primera = diego.registrarIngreso(100000);
        boolean segunda = diego.registrarIngreso(-2000);
        boolean tercera = diego.registrarGasto(30000);
        boolean cuarta = diego.registrarGasto(90000);

        System.out.println("Ingreso 1: " + primera);
        System.out.println("Ingreso 2: " + segunda);
        System.out.println("Gasto 1: " + tercera);
        System.out.println("Gasto 2: " + cuarta);

        System.out.println("Cantidad de ingresos: " + diego.getCantidadIngresos());
        System.out.println("Cantidad de gastos: " + diego.getCantidadGastos());
        System.out.println("Saldo: " + diego.getSaldo());
    }
}


// ¿Por qué se rechazó el segundo gasto?
// Se rechaza porque el valor del tercer gasto excede el saldo disponible y queda como false.