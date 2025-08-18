package exercicio35.model;

public class Lanche extends Prato {
    private String pao;
    private String recheio;
    private String molho;

    public Lanche(double precoVenda, String dataValidade, double peso, String pao, String recheio, String molho) {
        super(precoVenda, dataValidade, peso);
        this.pao = pao;
        this.recheio = recheio;
        this.molho = molho;
    }

    @Override
    public double calcularPreco() {
        return getPrecoVenda();
    }

    @Override
    public String toString() {
        return String.format("Lanche de %s no pão %s", recheio, pao);
    }
}