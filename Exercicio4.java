/*
* Soma de Ímpares em um Array: Crie um array de inteiros com números pré-definidos. 
* Utilize um laço for-each para percorrer o array e somar todos os números que forem ímpares. 
* Exiba o resultado final.
*/
import java.util.Arrays;
import java.util.List;
public class Exercicio4 {
    public static void main(String[] args) {
        // array de inteiros
        List<Integer> numeros = Arrays.asList(7,1,6,8,1);
        int soma = 0;

        // laco para soma
        for (int numero : numeros) {
            if (numero % 2 != 0) {
                soma += numero;
            }
        }

        // exibir resultado
        System.out.printf("A soma dos números ímpares é: %d", soma);
    }
}
