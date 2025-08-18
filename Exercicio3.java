/*
 * Adivinhe o Número: Gere um número aleatório entre 1 e 100. Peça ao usuário para adivinhar o número. 
 * Use um laço while para continuar pedindo um número até que o usuário acerte. A cada tentativa, dê uma dica se o palpite foi "muito alto" ou "muito baixo". 
 * No final, informe o número de tentativas.
 */
import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        // gerar um numero random
        int min = 1;
        int max = 100;
        int random = (int) (Math.random() * (max - min + 1) + min);
        int tentativas = 1;
        Scanner numeros = new Scanner(System.in);

        // pedir usuario acertar e adicionar as tentativas
        // dar dica ao palpite, caso esteja em uma diferença de 5
        System.out.println("Tente adivinhar o número entre 1 e 100");
        while (true) {
            System.out.print("Digite sua tentativa: ");
            int numero = numeros.nextInt();
            if (numero == random) {
                break;
            } else {
                int distancia = Math.abs(numero - random); 
                if (distancia <= 5) {
                    System.out.print("DICA: Você está perto\n");
                } else {
                    System.out.print("DICA: Você não está perto\n");
                }

                if (numero < random) {
                    System.out.print("DICA: Muito baixo\n\n");
                } else {
                    System.out.print("DICA: Muito alto\n\n");
                }

                tentativas++;
            }
        }

        // informar o numero de tentativas
        System.out.printf("VOCÊ ACERTOU!!!\\o/\nForam necessárias %d tentativas.", tentativas);
        numeros.close();
    }
}
