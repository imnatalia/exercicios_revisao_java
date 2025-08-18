// src/clientes/Cliente.java
package exercicio34.clientes;

import exercicio34.contas.Conta;
import java.util.ArrayList;
import java.util.List;

public abstract class Cliente {
    String nome;
    String email;
    protected List<Conta> contas;

    public Cliente(String nome, String email) {
        this.nome = nome;
        this.email = email;
        this.contas = new ArrayList<>();
    }

    public void adicionarConta(Conta conta) {
        this.contas.add(conta);
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
    
    public List<Conta> getContas() {
        return contas;
    }
    
    public abstract String getIdentificador();
}