/*
 * Classe Circulo com Encapsulamento: Crie uma classe Circulo com um atributo privado raio (double). 
 * Crie um construtor e os métodos getRaio e setRaio. 
 * No setRaio, adicione uma validação para garantir que o raio nunca seja um valor negativo ou zero 
 * (lance uma IllegalArgumentException se a condição não for atendida). 
 * Crie também um método calcularArea() que retorna a área do círculo (pi * raioˆ2).
 */
package exercicio6;

public class Circulo {
    private double raio;

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        if (raio <= 0) {
            throw new IllegalArgumentException("O raio deve ser maior que 0");
        }
        this.raio = raio;
    }

    public Circulo() {
        
    }

    public Double calcularArea() {
        return Math.PI * Math.pow(raio, 2);
    }

}
