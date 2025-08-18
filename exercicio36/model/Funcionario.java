package exercicio36.model;

public class Funcionario extends Pessoa {
    protected float salario;

    public Funcionario(String nome, Data nascimento, float salario) {
        super(nome, nascimento);
        this.salario = salario;
    }

    public float calculaImposto() {
        return this.salario * 0.03f;
    }

    @Override
    public void imprimeDados() {
        System.out.println("--- Dados do Funcionário ---");
        System.out.println("Nome: " + this.nome);
        System.out.println("Data de Nascimento: " + this.nascimento);
        System.out.printf("Salário: R$ %.2f\n", this.salario);
        System.out.printf("Imposto a ser pago: R$ %.2f\n", this.calculaImposto());
        System.out.println("----------------------------\n");
    }
}
