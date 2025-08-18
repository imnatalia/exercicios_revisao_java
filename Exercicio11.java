/*
 * Manipulando o Início e o Fim (LinkedList): Crie uma LinkedList para simular uma fila de atendimento. 
 * Adicione 5 nomes de clientes no final da fila. Em seguida, "atenda" os 2 primeiros clientes 
 * (removendo-os do início da lista). Por fim, adicione 2 novos clientes "prioritários" no início da fila. 
 * Exiba a ordem final da fila.
 */
import java.util.LinkedList;

public class Exercicio11 {
    public static void main(String[] args) {
        // criar uma linkedlist
        LinkedList<String> clientes = new LinkedList<>();

        // adicionar 5 nomes no final da fila
        String[] nomes = {"Maria", "Fernanda", "José", "Guilherme", "Carlos"};
        for(int i = 0; i < 5; i++){
            clientes.add(nomes[i]);
        }
        System.out.println("Clientes na fila:\n" + clientes);

        // atender 2 clientes
        clientes.remove(0);
        clientes.remove(0);
        System.out.println("Clientes na fila:\n" + clientes);

        // adicionar 2 clientes prioritarios
        clientes.addFirst("Ana");
        clientes.addFirst("Marcos");
        System.out.println("Clientes na fila ordenado:");
        for (int i = 0; i < clientes.size(); i++) {
            int j = i + 1;
            System.out.printf("%d. %s\n", j, clientes.get(i));
        }
    }
}
