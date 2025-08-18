/*
 * Mantendo a Ordem de Cadastro (LinkedHashMap): Crie um LinkedHashMap para armazenar produtos e 
 * seus respectivos códigos (ex: Integer como chave, String como valor). Adicione 5 produtos. 
 * Itere sobre o mapa e mostre que a ordem de exibição é a mesma da ordem de inserção.
 */

import java.util.LinkedHashMap;

public class Exercicio21 {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> produtos = new LinkedHashMap<>();
        produtos.put(1, "Mouse");
        produtos.put(2, "Teclado");
        produtos.put(3, "Headphone");
        produtos.put(4, "Camera");
        produtos.put(5, "Fone de ouvido");

        produtos.forEach( (index, nome) -> System.out.printf("%d. %s\n", index, nome) );
    }
}
