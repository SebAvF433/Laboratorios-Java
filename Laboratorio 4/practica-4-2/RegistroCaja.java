import java.util.ArrayList;
import java.util.List;

import movimiento.Movimiento;

public class RegistroCaja {
    public static void main(String[] args) {
        List<Movimiento> movimientos = new ArrayList<>();
        movimientos.add(new Movimiento("INGRESO", "Ventas", 250000));
        movimientos.add(new Movimiento("GASTO", "Papelería", 25000));
        movimientos.add(new Movimiento("INGRESO", "Servicio", 100000));
        movimientos.add(new Movimiento("GASTO", "Transporte", 18000));

        double ingresos = 0, gastos = 0;
        for (int i = 0; i < movimientos.size(); i++) {
            Movimiento m = movimientos.get(i);
            System.out.println((i + 1) + ". " + m);
            if (m.getTipo().equals("INGRESO")) ingresos += m.getValor();
            else gastos += m.getValor();
        }
        System.out.println("Total ingresos: " + ingresos);
        System.out.println("Total gastos: " + gastos);
        System.out.println("Movimientos: " + movimientos.size());
    }
}
