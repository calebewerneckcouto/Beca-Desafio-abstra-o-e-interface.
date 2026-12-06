package shapes.abstracao;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Usando CLASSE ABSTRATA ===");

        List<Forma> formas = List.of(new Circulo(2), new Quadrado(3));

        for (Forma f : formas) {
            f.imprimir(); // polimorfismo: cada uma calcula do seu jeito
        }
    }
}
