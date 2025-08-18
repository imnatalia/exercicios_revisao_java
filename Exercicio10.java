/*
 * Ordenando Números: Crie um ArrayList de Integer. Adicione 10 números inteiros aleatórios ou 
 * definidos por você. Utilize a classe Collections e seu método sort() para ordenar a lista em 
 * ordem crescente e, em seguida, exiba o resultado.
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Exercicio10 {
    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>();
        Random numerosAleatorios = new Random();
        for (int i = 0; i < 10; i++) {
            numeros.add(numerosAleatorios.nextInt(1000));
        }
        numeros.sort(null);
        System.out.println(numeros);
    }
}
