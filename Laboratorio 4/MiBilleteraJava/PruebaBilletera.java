public class PruebaBilletera {
    public static void main(String[] args) {
        Billetera billetera = new Billetera("Laura");
        comprobar(billetera.getSaldo() == 0, "Saldo inicial cero");
        comprobar(billetera.getMovimientos().isEmpty(), "Historial inicial vacío");
        comprobar(billetera.registrarIngreso(200000, "Salario"), "Ingreso válido");
        comprobar(billetera.getSaldo() == 200000, "Saldo después del ingreso");
        comprobar(billetera.registrarGasto(50000, "Transporte"), "Gasto válido");
        comprobar(billetera.getSaldo() == 150000, "Saldo después del gasto");
        int cantidad = billetera.getCantidadMovimientos();
        comprobar(!billetera.registrarGasto(300000, "Compras"), "Rechaza gasto superior al saldo");
        comprobar(billetera.getCantidadMovimientos() == cantidad, "Rechazo no agrega movimiento");
        comprobar(!billetera.registrarIngreso(0, "Salario"), "Rechaza ingreso cero");
        comprobar(!billetera.registrarGasto(-10, "Transporte"), "Rechaza gasto negativo");
        comprobar(!billetera.registrarIngreso(100, "   "), "Rechaza categoría vacía");

        Billetera otra = new Billetera("Carlos");
        otra.registrarIngreso(1000, "Trabajo");
        comprobar(otra.getCantidadMovimientos() == 1, "Historial independiente");
        comprobar(billetera.getCantidadMovimientos() == 2, "Primera billetera conserva historial");

        var copia = billetera.getMovimientos();
        copia.clear();
        comprobar(billetera.getCantidadMovimientos() == 2, "Copia no modifica historial original");
        System.out.println("Pruebas completadas.");
    }

    private static void comprobar(boolean condicion, String descripcion) {
        if (!condicion) throw new AssertionError("Falló: " + descripcion);
        System.out.println("OK: " + descripcion);
    }
}
