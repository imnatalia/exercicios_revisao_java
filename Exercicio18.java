/*
 * Dicionário Simples (HashMap): Crie um HashMap para funcionar como um dicionário de tradução 
 * simples (Português -> Inglês). Adicione 5 palavras e suas traduções. 
 * Peça ao usuário uma palavra em português e, se ela existir no mapa, exiba sua tradução.
 */

import java.util.HashMap;
import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {
        HashMap<String, String> wordsTraslation = new HashMap<>();
        wordsTraslation.put("fogo", "Fire");
        wordsTraslation.put("cópia", "Copy");
        wordsTraslation.put("valor", "Value");
        wordsTraslation.put("novo", "New");
        wordsTraslation.put("estático", "Static");

        System.out.print("Palavras que podem ser traduzidas: Fogo, Cópia, Valor, Novo, Estático\nDigite uma palavra: ");
        Scanner wordPT = new Scanner(System.in);
        String wordPTUser = wordPT.nextLine().toLowerCase().trim();
        if (wordsTraslation.containsKey(wordPTUser)) {
            System.out.printf("A tradução de %s é: %s", wordPTUser, wordsTraslation.get(wordPTUser));
        } else {
            System.out.println("Essa palavra não está em nosso dicionário :(");
        }

        wordPT.close();
    }
}
