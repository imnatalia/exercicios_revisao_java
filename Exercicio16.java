/*
 * Nomes em Ordem Alfabética (TreeSet): 
 * Crie um TreeSet de Strings e adicione 5 nomes de pessoas fora da ordem alfabética. 
 * Itere sobre o Set e observe que os nomes são impressos em ordem alfabética natural.
 */

import java.util.Arrays;
import java.util.TreeSet;

public class Exercicio16 {
    public static void main(String[] args) {
        TreeSet<String> names = new TreeSet<>(Arrays.asList("Camila", "Ana", "Eloisa", "Bruna", "Douglas"));
        for (String name : names) {
            System.out.println(name);
        }        

    }
}
