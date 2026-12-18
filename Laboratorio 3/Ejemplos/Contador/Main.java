package Contador;

public class Main {
    public static void main(String[] args){
        Contador visitas = new Contador();
        visitas.aumentar();
        visitas.aumentar();
        visitas.mostrar();
        System.out.println("=======================");

        Contador test = new Contador();
        test.mostrar();
    }
}
