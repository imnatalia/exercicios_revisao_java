package exercicio36;

import exercicio36.model.*;

public class TestaCadastro {
    public static void main(String[] args) {
        CadastroPessoas cadastro = new CadastroPessoas();

        // cadastrando cliente de cada tipo 
        Data dataCliente = new Data(15, 5, 1990);
        Cliente cliente = new Cliente("João da Silva", dataCliente, 101);
        cadastro.cadastraPessoa(cliente);

        Data dataFuncionario = new Data(22, 10, 1985);
        Funcionario funcionario = new Funcionario("Maria Souza", dataFuncionario, 3500.00f);
        cadastro.cadastraPessoa(funcionario);

        Data dataGerente = new Data(10, 1, 1980);
        Gerente gerente = new Gerente("Carlos Andrade", dataGerente, 8000.00f, "Vendas");
        cadastro.cadastraPessoa(gerente);

        // imprimindo todos
        cadastro.imprimeCadastro();
    }
}
