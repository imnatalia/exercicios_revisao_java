/*
 * Herança de Veiculo: Crie uma classe Veiculo com atributos marca e modelo. 
 * Em seguida, crie duas subclasses: Carro (que adiciona numeroDePortas) e Moto (que adiciona cilindradas). 
 * Sobrescreva o método toString() em todas as classes para exibir suas informações de forma completa.
 */
package exercicio7;

public class Exercicio7 {
    public static void main(String[] args) {
        Carro carro = new Carro("Chevrolet", "Cruze", 4);
        Moto moto = new Moto("Honda", "SLA", 110);
        
        String carroDesc = carro.toString();
        String motoDesc = moto.toString();
    
        System.out.printf("CARRO: %s\n\nMOTO: %s", carroDesc, motoDesc);
    }
}
