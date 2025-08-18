package exercicio34.produtos;

public class RendaFixa implements ProdutoInvestimento {
    private String nome;
    private String descricao;
    private double rendimentoMensalFixo;
    private int periodoCareciaDias;

    public RendaFixa(String nome, String descricao, double rendimentoMensalFixo, int periodoCareciaDias) {
        this.nome = nome;
        this.descricao = descricao;
        this.rendimentoMensalFixo = rendimentoMensalFixo;
        this.periodoCareciaDias = periodoCareciaDias;
    }

    @Override
    public String getNome() {
        return nome;
    }
    
    @Override
    public String getDescricao() {
        return descricao;
    }

    public int getPeriodoCareciaDias() {
        return periodoCareciaDias;
    }

    @Override
    public double calcularRendimento(double valorInvestido, int dias) {
        if (dias < this.periodoCareciaDias) {
            return 0.0;
        }
        double rendimentoDiario = rendimentoMensalFixo / 30.0;
        return valorInvestido * rendimentoDiario * dias;
    }

    @Override
    public String toString() {
        return String.format("Renda Fixa: %s (Rendimento: %.2f%% a.m., Carência: %d dias)",
                nome, rendimentoMensalFixo * 100, periodoCareciaDias);
    }
}