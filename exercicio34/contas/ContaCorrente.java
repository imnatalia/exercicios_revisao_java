package exercicio34.contas;

import exercicio34.clientes.Cliente;

public class ContaCorrente extends Conta {
    public ContaCorrente(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public double calcularRendimento(int dias) {
        return 0;
    }

    @Override
    public double calcularTaxaServico(int dias, Cliente cliente) {
        return 0;
    }
    
    @Override
    public String getTipo() {
        return "Conta Corrente";
    }
}