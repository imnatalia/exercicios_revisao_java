package exercicio36.model;

public class Cliente extends Pessoa {
    private int codigo;

    public Cliente(String nome, Data nascimento, int codigo) {
        super(nome, nascimento);
        this.codigo = codigo;
    }

    @Override
    public void imprimeDados() {
        System.out.println("--- Dados do Cliente ---");
        System.out.println("Nome: " + this.nome);
        System.out.println("Data de Nascimento: " + this.nascimento);
        System.out.println("Código: " + this.codigo);
        System.out.println("------------------------\n");
    }
}