# Shapes: classe abstrata x interface

Exercício simples com **duas formas** (`Circulo` e `Quadrado`) resolvido de dois jeitos:

1. `shapes.abstracao`: com **classe abstrata**
2. `shapes.interfaces`: com **interfaces pequenas**

```
src/main/java/shapes/
├── abstracao/
│   ├── Forma.java        (classe abstrata)
│   ├── Circulo.java      extends Forma
│   ├── Quadrado.java     extends Forma
│   └── Main.java
└── interfaces/
    ├── TemArea.java      (interface)
    ├── TemPerimetro.java (interface)
    ├── Circulo.java      implements TemArea, TemPerimetro
    ├── Quadrado.java     implements TemArea, TemPerimetro
    └── Main.java
```

---

## 1. Com classe abstrata

```java
public abstract class Forma {
    private final String nome;          // pode ter atributo
    public Forma(String nome) { ... }   // pode ter construtor

    public abstract double area();      // a filha é obrigada a implementar
    public abstract double perimetro();

    public void imprimir() { ... }      // método pronto, herdado pelas filhas
}

public class Circulo extends Forma { ... }
public class Quadrado extends Forma { ... }
```

Saída:
```
=== Usando CLASSE ABSTRATA ===
Círculo -> área: 12.57 | perímetro: 12.57
Quadrado -> área: 9.00 | perímetro: 12.00
```

---

## 2. Com interfaces pequenas

```java
public interface TemArea      { double area(); }
public interface TemPerimetro { double perimetro(); }

public class Circulo  implements TemArea, TemPerimetro { ... }
public class Quadrado implements TemArea, TemPerimetro { ... }
```

Saída:
```
=== Usando INTERFACES PEQUENAS ===
Área: 12.57
Área: 9.00
Perímetro: 12.57
Perímetro: 12.00
```

Quem só precisa de área pede só `TemArea`, sem depender de perímetro. Esse é o **I** do SOLID (*Interface Segregation*).

---

## 3. Diferença

| | Classe abstrata | Interface |
|---|---|---|
| Palavra-chave | `extends` | `implements` |
| Quantas por classe | Só **uma** | **Várias** |
| Atributos | ✅ Pode ter | ❌ Não (só constantes) |
| Construtor | ✅ | ❌ |
| Métodos prontos | ✅ | Só `default` |
| Ideia | "o que a classe **é**" | "o que a classe **sabe fazer**" |

**Regra prática:** use **classe abstrata** quando as filhas compartilham código (como o `nome` e o `imprimir()`). Use **interface** para definir um contrato pequeno.

---

## 4. SOLID em uma linha cada

- **S**: cada classe tem uma responsabilidade só.
- **O**: dá para criar uma forma nova sem mexer nas que já existem.
- **L**: um `Circulo` pode ser usado em qualquer lugar que espera uma `Forma`.
- **I**: interfaces pequenas (`TemArea`, `TemPerimetro`) em vez de uma interface grande.
- **D**: o código depende da abstração (`Forma`, `TemArea`), e não de `Circulo` ou `Quadrado`.

---

## Como rodar

No IntelliJ, use **File > Open** e escolha a pasta do projeto. Depois, abra um dos `Main.java` e clique no ▶ verde.
Requer JDK 17+.

## Subir para o GitHub

```bash
git init
git add .
git commit -m "Shapes: classe abstrata x interface"
git branch -M main
git remote add origin https://github.com/SEU_USUARIO/shapes-solid.git
git push -u origin main
```
