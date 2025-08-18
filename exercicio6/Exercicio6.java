/*
 * Classe Circulo com Encapsulamento: Crie uma classe Circulo com um atributo privado raio (double). 
 * Crie um construtor e os métodos getRaio e setRaio. 
 * No setRaio, adicione uma validação para garantir que o raio nunca seja um valor negativo ou zero 
 * (lance uma IllegalArgumentException se a condição não for atendida). 
 * Crie também um método calcularArea() que retorna a área do círculo (pi * raioˆ2).
 */
package exercicio6;
import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner raios = new Scanner(System.in);
        Circulo circulo = new Circulo();

        System.out.print("Digite um raio, maior que 0: ");
        Double raio = raios.nextDouble();
        circulo.setRaio(raio);
        Double area = circulo.calcularArea();
        
        System.out.printf("A area do circulo %.4f", area);
        raios.close();
    }
}