package cuenta_puntos;
public class Main {
    public static void main(String[] args) {
        CuentaPuntos juan = new CuentaPuntos("Juan");
        boolean primera = juan.sumarPuntos(100);
        boolean segunda = juan.sumarPuntos(-20);
        boolean tercera = juan.canjearPuntos(30);
        boolean cuarta = juan.canjearPuntos(90);

        System.out.println("Titular: " + juan.getTitular());
        System.out.println("Suma 1: " + primera);
        System.out.println("Suma 2: " + segunda);
        System.out.println("Canje 1: " + tercera);
        System.out.println("Canje 2: " + cuarta);
        System.out.println("Puntos disponibles: " + juan.consultarPuntos());
    }
}
