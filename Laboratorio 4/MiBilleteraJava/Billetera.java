import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import movimiento.Movimiento;

public class Billetera {
    private final String titular;
    private double saldo;
    private int cantidadIngresos;
    private int cantidadGastos;
    private double totalIngresos;
    private double totalGastos;
    private final List<Movimiento> movimientos;

    public Billetera(String titular) {
        if (titular == null || titular.isBlank())
            throw new IllegalArgumentException("El titular es obligatorio.");
        this.titular = titular.trim();
        this.saldo = 0;
        this.movimientos = new ArrayList<>();
    }

    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }
    public int getCantidadIngresos() { return cantidadIngresos; }
    public int getCantidadGastos() { return cantidadGastos; }
    public double getTotalIngresos() { return totalIngresos; }
    public double getTotalGastos() { return totalGastos; }
    public int getCantidadMovimientos() { return movimientos.size(); }

    public boolean registrarIngreso(double valor, String categoria) {
        if (!montoValido(valor) || !categoriaValida(categoria)) return false;
        Movimiento movimiento = new Movimiento("INGRESO", categoria, valor);
        saldo += valor;
        cantidadIngresos++;
        totalIngresos += valor;
        movimientos.add(movimiento);
        return true;
    }

    public boolean registrarGasto(double valor, String categoria) {
        if (!montoValido(valor) || !categoriaValida(categoria) || valor > saldo) return false;
        Movimiento movimiento = new Movimiento("GASTO", categoria, valor);
        saldo -= valor;
        cantidadGastos++;
        totalGastos += valor;
        movimientos.add(movimiento);
        return true;
    }

    private boolean montoValido(double valor) {
        return Double.isFinite(valor) && valor > 0;
    }

    private boolean categoriaValida(String categoria) {
        return categoria != null && !categoria.isBlank();
    }

    public List<Movimiento> getMovimientos() {
        return new ArrayList<>(movimientos);
    }

    public List<Movimiento> buscarPorTipo(String tipo) {
        List<Movimiento> encontrados = new ArrayList<>();
        if (tipo == null) return encontrados;
        String tipoNormalizado = tipo.trim().toUpperCase();
        if (!tipoNormalizado.equals("INGRESO") && !tipoNormalizado.equals("GASTO"))
            return encontrados;
        for (Movimiento movimiento : movimientos) {
            if (movimiento.getTipo().equals(tipoNormalizado))
                encontrados.add(movimiento);
        }
        return encontrados;
    }

    public Set<String> getCategorias() {
        Set<String> categorias = new HashSet<>();
        for (Movimiento movimiento : movimientos)
            categorias.add(movimiento.getCategoria());
        return categorias;
    }

    public Map<String, Double> gastosPorCategoria() {
        Map<String, Double> totales = new HashMap<>();
        for (Movimiento movimiento : movimientos) {
            if (movimiento.getTipo().equals("GASTO")) {
                String categoria = movimiento.getCategoria();
                double anterior = totales.getOrDefault(categoria, 0.0);
                totales.put(categoria, anterior + movimiento.getValor());
            }
        }
        return totales;
    }
}
