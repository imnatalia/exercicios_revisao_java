/*
 * Removendo Duplicatas: Crie um ArrayList de Integer que contenha números duplicados. 
 * Escreva um código que receba esta lista e retorne uma nova coleção sem os elementos duplicados. 
 * (Dica: a forma mais fácil é usar um HashSet).
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class Exercicio13 {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 3, 1, 5));
        HashSet<Integer> numbersNoDoubles = new HashSet<>();
        for (int number : numbers) {
            numbersNoDoubles.add(number);
        }
        System.out.println("Lista de números não duplicados: " + numbersNoDoubles);
    }
}
