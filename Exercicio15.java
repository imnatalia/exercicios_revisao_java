/*
 * Ordem de Inserção (LinkedHashSet): Crie um LinkedHashSet e adicione os nomes dos dias
 * da semana fora de ordem (ex: "Quarta", "Segunda", "Sexta"). 
 * Itere sobre o Set e imprima os elementos para verificar que eles são exibidos na ordem
 * exata em que foram inseridos.
 */

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

public class Exercicio15 {
    public static void main(String[] args) {
        LinkedHashSet<String> semana = new LinkedHashSet<>();
        List<String> diasSemana = Arrays.asList("Quarta", "Sexta", "Segunda", "Domingo", "Terça", "Sábado", "Quinta");
        semana.addAll(diasSemana);
        for (String diaSemana : semana) {
            System.out.println(diaSemana);
        }
     }
}
