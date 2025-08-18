package exercicio35.model;

public class Pizza extends Prato {
    private String molho;
    private String recheio;
    private String borda;

    public Pizza(double precoVenda, String dataValidade, double peso, String molho, String recheio, String borda) {
        super(precoVenda, dataValidade, peso);
        this.molho = molho;
        this.recheio = recheio;
        this.borda = borda;
    }

    @Override
    public double calcularPreco() {
        return getPrecoVenda();
    }

    @Override
    public String toString() {
        return String.format("Pizza de %s com borda de %s", recheio, borda);
    }
}
