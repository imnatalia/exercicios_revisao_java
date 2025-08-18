/*
 * Agenda de Contatos: Use um HashMap para criar uma agenda onde a chave é o nome do contato (String) 
 * e o valor é o número de telefone (String). Permita ao usuário: adicionar um novo contato, 
 * buscar um telefone pelo nome e listar todos os contatos (nome e telefone).
 */

import java.util.HashMap;
import java.util.Scanner;

public class Exercicio20 {
    public static void main(String[] args) {
        HashMap<String, String> agenda = new HashMap<>();
        Scanner opcoes = new Scanner(System.in);
        int opcao;
        do {
            System.out.println("Menu da Agenda de Contatos:");
            System.out.println("1 - Adicionar novo contato");
            System.out.println("2 - Buscar telefone pelo nome");
            System.out.println("3 - Listar todos os contatos");
            System.out.println("4 - Sair");
            opcao = opcoes.nextInt();
            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome: ");
                    Scanner scanner = new Scanner(System.in);
                    String nome = scanner.nextLine();
                    System.out.print("Digite o telefone: ");
                    String telefone = scanner.nextLine();
                    agenda.put(nome, telefone);
                    break;
                case 2:
                    System.out.println("Digite o nome que desesja buscar: ");
                    Scanner nomeBusca = new Scanner(System.in);
                    System.out.println("Telefone: " + agenda.get(nomeBusca.nextLine()));
                    break;
                case 3:
                    if (agenda.isEmpty()) {
                        System.out.println("Não há contatos na agenda.");
                    } else {
                        agenda.forEach((n, t) -> {
                            System.out.println(n + ": " + t);
                        });
                    }
                    break;
                case 4:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Digite uma opção válida.");
                    break;
            }
        } while (opcao != 4);
        opcoes.close();
    }
}
