package exercicio26;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * Catálogo de Produtos por Categoria: Crie uma estrutura de dados para um catálogo de produtos. 
 * Use um Map<String, List<Produto>>, onde a chave é o nome da categoria (ex: "Eletrônicos") e o 
 * valor é uma lista de objetos da classe Produto pertencentes àquela categoria. Popule a estrutura 
 * com alguns dados e depois escreva um código para listar todos os produtos de uma categoria específica.
 */
public class Exercicio26 {
    public static void main(String[] args) {
        Map<String, List<Produtos>> estrutura = new HashMap<>();
        List<Produtos> eletronicos = new ArrayList<Produtos>(Arrays.asList(
                new Produtos("Teclado", 129.99),
                new Produtos("Notebook", 2229.99),
                new Produtos("Monitor", 1229.99)));
        List<Produtos> alimento = new ArrayList<Produtos>(Arrays.asList(
                new Produtos("Leite", 12.99),
                new Produtos("Chocolate", 9.99),
                new Produtos("Macarrão", 9.99)));
        List<Produtos> decoracao = new ArrayList<Produtos>(Arrays.asList(
                new Produtos("Vaso", 229.99),
                new Produtos("Almofada", 29.99),
                new Produtos("Mesa", 129.99)));
        estrutura.put("eletronico", eletronicos);
        estrutura.put("alimento", alimento);
        estrutura.put("decoração", decoracao);

        String categoria = "decoração";
        for (Produtos item : estrutura.get(categoria)) {
            System.out.println(item.nome + " R$" + item.preco);
        }
    }
}
