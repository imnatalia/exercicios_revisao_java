import java.util.Scanner;

/*
 * Tabuada com for: Peça ao usuário um número inteiro. Use um laço for tradicional para calcular e exibir a tabuada de multiplicação desse número, do 1 ao 10. (Ex: "5 x 1 = 5", "5 x 2 = 10", ...).
 */

public class Exercicio2 {
    public static void main(String[] args) {
        // numero inteiro
        Scanner numero = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int num = numero.nextInt();

        // for pra calculo e exibicao
        for (int i = 1; i <= 10; i++) {
            int multiplicacao = i * num;
            System.out.printf("%d x %d = %d\n", i, num, multiplicacao);
        }

        numero.close();
    }
}
