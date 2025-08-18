package exercicio34.clientes;

public class PessoaFisica extends Cliente {
    private String cpf;

    public PessoaFisica(String nome, String email, String cpf) {
        super(nome, email);
        this.cpf = cpf;
    }
    
    @Override
    public String getIdentificador() {
        return this.cpf;
    }
}