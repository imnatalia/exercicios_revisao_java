package exercicio34.produtos;

public interface ProdutoInvestimento {
    String getNome();
    String getDescricao();
    double calcularRendimento(double valorInvestido, int dias);
}
