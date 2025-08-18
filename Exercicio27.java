/*
 * Sorteio de Ganhadores Únicos: Crie uma lista (ArrayList) com nomes de participantes, 
 * permitindo que alguns nomes se repitam. Escreva um método que realize um sorteio: 
 * ele deve primeiro garantir que cada participante seja considerado apenas uma vez 
 * (mesmo que seu nome apareça várias vezes) e depois sortear aleatoriamente 3 nomes únicos
 * para serem os ganhadores.
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;

public class Exercicio27 {
    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<>(Arrays.asList("Carla", "Leonardo", "Francisco", "Carla", "Sabrina"));
        HashSet<String> nomesSemRepeticao = new HashSet<>();
        nomesSemRepeticao.addAll(nomes);
        nomes.clear();
        for (String nome : nomesSemRepeticao) {
            nomes.add(nome);
        }
        Random random = new Random();
        int numero = random.nextInt(nomes.size());
        System.out.printf("A pessoa sorteada foi: %s", nomes.get(numero));
    }
}
