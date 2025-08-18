/*
 * Invertendo uma Frase: Peça ao usuário uma frase. Use um Deque (como uma pilha) 
 * para armazenar cada palavra da frase. Em seguida, desempilhe as palavras uma a uma 
 * para formar e exibir a frase na ordem inversa.
 */

import java.util.ArrayDeque;
import java.util.Scanner;

public class Exercicio28 {
    public static void main(String[] args) {
        System.out.println("Digite uma frase");
        Scanner scanner = new Scanner(System.in);
        String frase = scanner.nextLine();
        ArrayDeque<String> palavras = new ArrayDeque<>();
        for (String palavra : frase.split(" ")) {
            palavras.push(palavra);
        }
        while (!palavras.isEmpty()) {
            System.out.print(palavras.pop() + " ");
        }
        scanner.close();
    }
}
