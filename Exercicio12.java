/*
 * Busca por Elemento: Crie um ArrayList de Strings com nomes de cidades. 
 * Peça ao usuário para digitar o nome de uma cidade. 
 * Verifique se a cidade está presente na lista usando o método contains(). 
 * Se estiver, informe o índice da sua primeira ocorrência usando o método indexOf().
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>(Arrays.asList("SÃO PAULO", "RIO DE JANEIRO", "FORTALEZA", "CURITIBA", "MANAUS", "SALVADOR"));
        
        System.out.println("Digite uma cidade: ");
        Scanner city = new Scanner(System.in);
        String cityUser = city.nextLine().toUpperCase().trim();
        if (cities.contains(cityUser)) {
            System.out.printf("A cidade está na lista de cidades no index %d.", cities.indexOf(cityUser));
        } else {
            System.out.println("A cidade não está na lista de cidades.");
        }

        city.close();
    }
}
