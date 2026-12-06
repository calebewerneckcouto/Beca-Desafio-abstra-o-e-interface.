package shapes.interfaces;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Usando INTERFACES PEQUENAS ===");

        // Quem só precisa de área pede só TemArea.
        List<TemArea> comArea = List.of(new Circulo(2), new Quadrado(3));
        for (TemArea f : comArea) {
            System.out.printf("Área: %.2f%n", f.area());
        }

        // Quem só precisa de perímetro pede só TemPerimetro.
        List<TemPerimetro> comPerimetro = List.of(new Circulo(2), new Quadrado(3));
        for (TemPerimetro f : comPerimetro) {
            System.out.printf("Perímetro: %.2f%n", f.perimetro());
        }
    }
}
