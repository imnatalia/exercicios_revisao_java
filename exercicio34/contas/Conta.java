package exercicio34.contas;

import exercicio34.clientes.Cliente;

public abstract class Conta {
    private static int contadorContas = 0;
    protected int numeroConta;
    protected double saldo;

    public Conta(double saldoInicial) {
        this.numeroConta = ++contadorContas;
        this.saldo = saldoInicial;
    }

    public double getSaldo() {
        return saldo;
    }
    
    public int getNumeroConta() {
        return numeroConta;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        }
    }

    public abstract double calcularRendimento(int dias);
    public abstract double calcularTaxaServico(int dias, Cliente cliente);
    public abstract String getTipo();
}