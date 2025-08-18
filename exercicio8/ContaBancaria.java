package exercicio8;

public class ContaBancaria {
    String titular;
    double saldo;

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void sacar(double valor) throws SaldoInsuficienteException {
        if (this.saldo != 0 && this.saldo > valor) {
            this.saldo = this.saldo - valor;
        } else {
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }
    }
}
