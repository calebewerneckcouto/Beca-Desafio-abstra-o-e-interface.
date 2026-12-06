package shapes.abstracao;

// Classe abstrata: não dá para fazer "new Forma()".
// Ela guarda o que é COMUM (o nome) e obriga as filhas a implementar o resto.
public abstract class Forma {

    private final String nome;

    public Forma(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public abstract double area();

    public abstract double perimetro();

    // Método concreto: escrito uma vez só e herdado pelas filhas.
    public void imprimir() {
        System.out.printf("%s -> área: %.2f | perímetro: %.2f%n", nome, area(), perimetro());
    }
}
