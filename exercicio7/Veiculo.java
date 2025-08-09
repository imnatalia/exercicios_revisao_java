/*
 * Herança de Veiculo: Crie uma classe Veiculo com atributos marca e modelo. 
 * Em seguida, crie duas subclasses: Carro (que adiciona numeroDePortas) e Moto (que adiciona cilindradas). 
 * Sobrescreva o método toString() em todas as classes para exibir suas informações de forma completa.
 */
package exercicio7;

public class Veiculo {
    String marca;
    String modelo;
    
    public Veiculo() { }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public String toString() {
        return getMarca() + " " + getModelo();
    }
}

