import java.util.Scanner;

/**
 * Calculadora de Média: Escreva um programa que utiliza a classe Scanner para
 * ler 3 notas de um aluno. Calcule e exiba a média aritmética das notas. Em
 * seguida, usando uma estrutura if-else, informe se o aluno foi "Aprovado"
 * (média >= 7), "Recuperação" (média >= 5 e < 7) ou "Reprovado" (média < 5).
 */
public class Exercicio1 {
    public static void main(String[] args) {
        // ler 3 notas
        Scanner notas = new Scanner(System.in);
        System.out.println("Digite a primeira nota: ");
        float nota1 = notas.nextFloat();
        System.out.println("Digite a segunda nota: ");
        float nota2 = notas.nextFloat();
        System.out.println("Digite a terceira nota: ");
        float nota3 = notas.nextFloat();

        // calcular média
        float media = (nota1 + nota2 + nota3) / 3;

        // exibir aprovacao
        if(media >= 7) {
            System.out.println("Aprovado");
        }
        else if(media < 5) {
            System.out.println("Reprovado");
        }
        else {
            System.out.println("Recuperação");
        }

        notas.close();
    }
}