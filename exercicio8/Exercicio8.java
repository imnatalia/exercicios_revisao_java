/*
 * Exceção Personalizada SaldoInsuficienteException: Reutilizando a ideia da ContaBancaria da aula, 
 * crie sua própria exceção checada SaldoInsuficienteException. 
 * Modifique o método sacar para que, em vez de retornar false, ele lance essa exceção quando o saldo for insuficiente. 
 * Crie uma classe de teste para tratar essa exceção com um bloco try-catch.
 */
package exercicio8;

public class Exercicio8 {
    public static void main(String[] args) {
        try {
            ContaBancaria conta = new ContaBancaria();
            conta.setSaldo(1900);
            conta.sacar(2000);
            System.out.println("Novo saldo: " + conta.getSaldo());
        } catch (SaldoInsuficienteException e) {
            System.out.println("Falha " + e.getMessage());
        }
    }
}
