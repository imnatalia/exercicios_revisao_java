/*
 * Classe Carro: Crie uma classe Carro com os seguintes atributos privados: 
 * marca (String), modelo (String) e ano (int). Implemente um construtor para 
 * inicializar esses atributos e métodos públicos getters para cada um deles. 
 * Adicione um método exibirInfo() que imprime os detalhes do carro.
 */
package exercicio5;

public class Carro {
    private String marca;
    private String modelo;
    private Integer ano;

    public Carro(String marca, String modelo, Integer ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;        
    }

    public Integer getAno() {
        return ano;
    }
    
    public String getMarca() {
        return marca;
    }
    
    public String getModelo() {
        return modelo;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void exibirInfo() {
        System.out.printf("Marca: %s\nModelo: %s\nAno: %d", this.marca, this.modelo, this.ano);
    }

}

