package exercicio17;

public class Produto implements Comparable<Produto> {
    String nome;
    double preco;
    
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }
    
    @Override
    public int compareTo(Produto other) {
        return Double.compare(this.preco, other.preco);
    }
}
