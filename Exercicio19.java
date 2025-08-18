/*
 * Contador de Frequência de Palavras: Crie uma String contendo um parágrafo de texto. 
 * Use um HashMap<String, Integer> para contar a frequência de cada palavra no texto. 
 * Ao final, itere sobre o mapa e exiba cada palavra e sua contagem.
 */

import java.util.HashMap;

public class Exercicio19 {
    public static void main(String[] args) {
        String paragrafo = "a aranha arranha a rã a rã arranha a aranha nem a aranha arranha a rã nem a rã arranha a aranha";
        String[] palavras = paragrafo.split(" ");
        HashMap<String, Integer> repeticao = new HashMap<>();
        
        for (String palavra : palavras) {
            int i = 1;
            if (palavra.length() > 1) {
                if (repeticao.containsKey(palavra)) {
                    i = repeticao.get(palavra) + 1;
                }
                repeticao.put(palavra, i);
            }
        }
        System.out.println(repeticao);
    }
}
