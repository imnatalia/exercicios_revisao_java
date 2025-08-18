package exercicio35.model;

public abstract class Prato {
    private double precoVenda;
    private String dataValidade;
    private double peso;

    public Prato(double precoVenda, String dataValidade, double peso) {
        this.precoVenda = precoVenda;
        this.dataValidade = dataValidade;
        this.peso = peso;
    }

    public double getPrecoVenda() {
        return precoVenda;
    }

    public abstract double calcularPreco();

    @Override
    public abstract String toString();
}