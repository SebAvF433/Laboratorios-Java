import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import movimiento.Movimiento;

public class GastosPorCategoria {
    public static void main(String[] args) {
        List<Movimiento> movimientos = new ArrayList<>();
        movimientos.add(new Movimiento("GASTO", "Transporte", 30000));
        movimientos.add(new Movimiento("GASTO", "Alimentación", 45000));
        movimientos.add(new Movimiento("GASTO", "Transporte", 20000));
        movimientos.add(new Movimiento("INGRESO", "Salario", 1500000));
        movimientos.add(new Movimiento("GASTO", "Salud", 40000));

        Map<String, Double> totales = new HashMap<>();
        for (Movimiento m : movimientos) {
            if (m.getTipo().equals("GASTO"))
                totales.put(m.getCategoria(),
                    totales.getOrDefault(m.getCategoria(), 0.0) + m.getValor());
        }
        for (Map.Entry<String, Double> e : totales.entrySet())
            System.out.println(e.getKey() + ": $" + e.getValue());
    }
}
