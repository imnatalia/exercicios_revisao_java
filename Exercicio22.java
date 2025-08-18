/*
 * Listagem Ordenada (TreeMap): Crie um TreeMap para armazenar as notas de alunos em uma prova, 
 * onde a chave é o nome do aluno (String) e o valor é a nota (Double). Adicione 5 alunos 
 * fora de ordem alfabética. Ao listar os alunos e suas notas, observe que o TreeMap os 
 * exibe em ordem alfabética pelo nome.
 */

import java.util.TreeMap;

public class Exercicio22 {
    public static void main(String[] args) {
        TreeMap<String, Double> notas = new TreeMap<>();
        notas.put("Laura", 4.0);
        notas.put("Paulo", 7.0);
        notas.put("Ana", 10.0);
        notas.put("Bernado", 8.0);
        notas.put("Camila", 9.0);

        notas.forEach( (nome, nota) -> System.out.println(nome + ": " + nota) );
    }
}
