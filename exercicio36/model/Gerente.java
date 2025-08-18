package exercicio36.model;

public class Gerente extends Funcionario {
    private String area;

    public Gerente(String nome, Data nascimento, float salario, String area) {
        super(nome, nascimento, salario);
        this.area = area;
    }

    @Override
    public float calculaImposto() {
        return this.salario * 0.05f;
    }

    @Override
    public void imprimeDados() {
        System.out.println("--- Dados do Gerente ---");
        System.out.println("Nome: " + this.nome);
        System.out.println("Data de Nascimento: " + this.nascimento);
        System.out.println("Área: " + this.area);
        System.out.printf("Salário: R$ %.2f\n", this.salario);
        System.out.printf("Imposto a ser pago: R$ %.2f\n", this.calculaImposto());
        System.out.println("------------------------\n");
    }
}