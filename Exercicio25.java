/*
 * Pilha de Livros (Deque como Stack): Use um ArrayDeque para simular uma pilha de livros. 
 * Permita ao usuário "empilhar" 3 livros (push). Depois, "desempilhe" um livro (pop) e 
 * veja qual foi removido (o último que entrou). Por fim, use peek para "espiar" o livro que 
 * está no topo da pilha sem removê-lo.
 */

import java.util.ArrayDeque;
import java.util.Scanner;

public class Exercicio25 {
    public static void main(String[] args) {
        ArrayDeque<String> livros = new ArrayDeque<>();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o nome de um livro: ");
        livros.push(scanner.nextLine());
        System.out.println("Digite outro: ");
        livros.push(scanner.nextLine());
        System.out.println("Digite outro: ");
        livros.push(scanner.nextLine());

        String livroExcluido = livros.pop();
        System.out.println("Livro excluido: " + livroExcluido);
        System.out.println("Livro no topo: " + livros.peek());
        scanner.close();
    }   
}
