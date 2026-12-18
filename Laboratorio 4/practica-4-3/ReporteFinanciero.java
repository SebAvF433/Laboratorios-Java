import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import movimiento.Movimiento;

public class ReporteFinanciero {
    public static void main(String[] args) {
        List<Movimiento> movimientos = new ArrayList<>();
        movimientos.add(new Movimiento("INGRESO", "Salario", 1500000));
        movimientos.add(new Movimiento("GASTO", "Transporte", 30000));
        movimientos.add(new Movimiento("GASTO", "Alimentación", 45000));
        movimientos.add(new Movimiento("GASTO", "Transporte", 20000));
        movimientos.add(new Movimiento("INGRESO", "Otros", 100000));
        movimientos.add(new Movimiento("GASTO", "Salud", 40000));

        Set<String> todas = new HashSet<>();
        Set<String> categoriasGasto = new HashSet<>();
        Map<String, Double> gastos = new HashMap<>();
        for (Movimiento m : movimientos) {
            todas.add(m.getCategoria());
            if (m.getTipo().equals("GASTO")) {
                categoriasGasto.add(m.getCategoria());
                gastos.put(m.getCategoria(),
                    gastos.getOrDefault(m.getCategoria(), 0.0) + m.getValor());
            }
        }
        System.out.println("Todas las categorías: " + todas);
        System.out.println("Categorías de gastos: " + categoriasGasto);
        System.out.println("Gastos por categoría: " + gastos);
        System.out.println("Categorías de gasto distintas: " + categoriasGasto.size());
    }
}
