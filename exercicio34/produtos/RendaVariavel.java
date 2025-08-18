// src/produtos/RendaVariavel.java
package exercicio34.produtos;

public class RendaVariavel implements ProdutoInvestimento {
    private String nome;
    private String descricao;
    private double rendimentoMensalEsperado;

    public RendaVariavel(String nome, String descricao, double rendimentoMensalEsperado) {
        this.nome = nome;
        this.descricao = descricao;
        this.rendimentoMensalEsperado = rendimentoMensalEsperado;
    }
    
    @Override
    public String getNome() {
        return nome;
    }
    
    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public double calcularRendimento(double valorInvestido, int dias) {
        double rendimentoDiario = rendimentoMensalEsperado / 30.0;
        return valorInvestido * rendimentoDiario * dias;
    }
    
    @Override
    public String toString() {
        return String.format("Renda Variável: %s (Rendimento Esperado: %.2f%% a.m.)",
                nome, rendimentoMensalEsperado * 100);
    }
}