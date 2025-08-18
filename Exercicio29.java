/*
 * Histórico de Navegação: Use uma LinkedList para simular o histórico de um navegador. 
 * Crie métodos visitar(String url), voltar() e avancar(). O método voltar deve navegar 
 * para a URL anterior no histórico, e o avancar para a próxima, gerenciando um "ponteiro" 
 * ou índice da página atual.

 */

import java.util.LinkedList;

public class Exercicio29 {
    LinkedList<String> historico = new LinkedList<>();

    public void main(String[] args) {
        visitar(0, "site.com");
        System.out.println("Você está acessando " + historico.get(0));

        visitar(1, "site.br");
        System.out.println("Você está acessando " + historico.get(1));

        voltar(1);

        avancar(0);
    }

    public void visitar(int index, String url) {
        historico.add(index, url);
    }

    public void voltar(int index) {
        System.out.println("Você voltou e está acessando " + historico.get(index - 1));
    }

    public void avancar(int index) {
        System.out.println("Você avançou e está acessando " + historico.get(index + 1));
    }

    public int randomNum() {
        int random = (int) (Math.random() * 100);
        return random;
    }
}
