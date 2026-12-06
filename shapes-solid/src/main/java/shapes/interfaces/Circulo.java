package shapes.interfaces;

// Uma classe pode implementar VÁRIAS interfaces.
public class Circulo implements TemArea, TemPerimetro {

    private final double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double area() {
        return Math.PI * raio * raio;
    }

    @Override
    public double perimetro() {
        return 2 * Math.PI * raio;
    }
}
