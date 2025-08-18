package exercicio34.contas;

import exercicio34.clientes.*;
import java.util.ArrayList;
import java.util.List;
import exercicio34.produtos.ProdutoInvestimento;

public class ContaInvestimentoAutomatico extends Conta {
    private List<ProdutoInvestimento> produtos;

    public ContaInvestimentoAutomatico(double saldoInicial) {
        super(saldoInicial);
        this.produtos = new ArrayList<>();
    }
    
    public void adicionarProduto(ProdutoInvestimento produto) {
        this.produtos.add(produto);
    }

    @Override
    public double calcularRendimento(int dias) {
        double rendimentoTotal = 0;
        for (ProdutoInvestimento produto : produtos) {
            rendimentoTotal += produto.calcularRendimento(this.saldo, dias);
        }
        return rendimentoTotal;
    }

    @Override
    public double calcularTaxaServico(int dias, Cliente cliente) {
        double rendimento = calcularRendimento(dias);
        if (cliente instanceof PessoaFisica) {
            return rendimento * 0.001;
        } else if (cliente instanceof PessoaJuridica) {
            return rendimento * 0.0015;
        }
        return 0;
    }
    
    @Override
    public String getTipo() {
        return "Conta Investimento Automático";
    }
}