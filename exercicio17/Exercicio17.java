package exercicio17;

import java.util.TreeSet;

/*
 * Objetos Personalizados em um TreeSet: Crie uma classe Produto com nome (String) e preco (double). 
 * Faça com que a classe Produto implemente a interface Comparable para que os produtos sejam ordenados
 *  pelo preço (do menor para o maior). Crie um TreeSet<Produto> e adicione alguns produtos para testar 
 * a ordenação.
 */
public class Exercicio17 {
    public static void main(String[] args) {
        TreeSet<Produto> produtos = new TreeSet<>();
        produtos.add(new Produto("Macarrão", 2.99));
        produtos.add(new Produto("Arroz", 12.99));
        produtos.add(new Produto("Suco", 0.99));
        produtos.add(new Produto("Açúcar", 5.99));
        
        for (Produto produto : produtos) {
            System.out.println(produto.nome);
        }
    }
}
