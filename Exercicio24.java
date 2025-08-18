/*
 * Fila de Impressão (Queue): Simule uma fila de impressão. 
 * Crie uma Queue (usando LinkedList como implementação) e adicione 5 documentos 
 * (Strings com nomes como "Documento1.pdf", "Foto.png", etc.). Em seguida, processe a fila, 
 * "imprimindo" (removendo) cada documento e exibindo seu nome na ordem em que entraram.
 */

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Exercicio24 {
    public static void main(String[] args) {
        LinkedList<String> fila = new LinkedList<>();
        List<String> nomes = Arrays.asList("documento.pdf", "foto.png", "documento2.pdf", "foto2.png", "foto3.png"); 
        fila.addAll(nomes);
        for (String doc : nomes) {
            System.out.printf("Imprimindo %s...\n", doc);
            fila.remove(doc);
        }
    }
}
