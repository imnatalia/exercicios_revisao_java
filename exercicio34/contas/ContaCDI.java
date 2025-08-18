package exercicio34.contas;

import exercicio34.clientes.Cliente;

public class ContaCDI extends Conta {
    private static final double CDI_DIARIO = 13.0 / 100.0 / 365.0;
    private static final double TAXA_SERVICO = 0.0007;

    public ContaCDI(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public double calcularRendimento(int dias) {
        return this.saldo * CDI_DIARIO * dias;
    }

    @Override
    public double calcularTaxaServico(int dias, Cliente cliente) {
        double rendimento = calcularRendimento(dias);
        return rendimento * TAXA_SERVICO;
    }
    
    @Override
    public String getTipo() {
        return "Conta CDI";
    }
}