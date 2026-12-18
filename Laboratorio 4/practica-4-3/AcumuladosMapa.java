import java.util.HashMap;
import java.util.Map;

public class AcumuladosMapa {
    public static void main(String[] args) {
        Map<String, Double> totales = new HashMap<>();
        acumular(totales, "Transporte", 30000);
        acumular(totales, "Transporte", 45000);
        for (Map.Entry<String, Double> entrada : totales.entrySet())
            System.out.println(entrada.getKey() + ": $" + entrada.getValue());
    }

    private static void acumular(Map<String, Double> mapa, String categoria, double valor) {
        double anterior = mapa.getOrDefault(categoria, 0.0);
        mapa.put(categoria, anterior + valor);
    }
}
