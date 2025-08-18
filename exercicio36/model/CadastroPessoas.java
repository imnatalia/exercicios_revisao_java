package exercicio36.model;

public class CadastroPessoas {
    private Pessoa[] pessoas;
    private int qtdAtual;

    public CadastroPessoas() {
        this.pessoas = new Pessoa[10];
        this.qtdAtual = 0;
    }

    public void cadastraPessoa(Pessoa p) {
        if (qtdAtual < pessoas.length) {
            this.pessoas[qtdAtual] = p;
            this.qtdAtual++;
            System.out.println("Pessoa cadastrada com sucesso!");
        } else {
            System.out.println("Erro: Cadastro está cheio!");
        }
    }

    public void imprimeCadastro() {
        System.out.println("\n======= IMPRIMINDO CADASTRO COMPLETO =======");
        for (int i = 0; i < qtdAtual; i++) {
            this.pessoas[i].imprimeDados();
        }
    }
}