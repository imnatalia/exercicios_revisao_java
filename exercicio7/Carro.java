package exercicio7;

public class Carro extends Veiculo {
    Integer numeroDePortas;
    
    public Carro(String marca, String modelo, int numeroDePortas) {
        this.marca = marca;
        this.modelo = modelo;
        this.numeroDePortas = numeroDePortas;
    }

    public Integer getNumeroDePortas() {
        return numeroDePortas;
    }

    public void setNumeroDePortas(Integer numeroDePortas) {
        this.numeroDePortas = numeroDePortas;
    }

    @Override
    public String toString() {
        return super.toString() + " " + getNumeroDePortas();
    }
}