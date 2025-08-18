package exercicio35;

import exercicio35.model.Lanche;
import exercicio35.model.Pedido;
import exercicio35.model.Pizza;
import exercicio35.model.Salgadinho;

public class Exercicio35 {
    // exemplo de funcionamento
    public static void main(String[] args) {
        // pratos que a lanchonete oferece
        Pizza pizzaCalabresa = new Pizza(45.00, "20/08/2025", 800, "Tomate", "Calabresa", "Catupiry");
        Lanche xTudo = new Lanche(25.50, "19/08/2025", 450, "Brioche", "Hambúrguer de Picanha", "Maionese da Casa");
        Salgadinho coxinha = new Salgadinho(8.00, "18/08/2025", 150, "Frito", "Mandioca", "Frango com Catupiry");
        Salgadinho esfiha = new Salgadinho(7.50, "18/08/2025", 130, "Assado", "Tradicional", "Carne");

        // novo pedido
        System.out.println("Criando um novo pedido para o cliente 'Carlos'...");
        Pedido pedidoDoCarlos = new Pedido("Carlos", 0.10); // 10% de taxa de serviço

        // itens consumidos
        pedidoDoCarlos.adicionarPrato(pizzaCalabresa);
        pedidoDoCarlos.adicionarPrato(xTudo);
        pedidoDoCarlos.adicionarPrato(coxinha);
        pedidoDoCarlos.adicionarPrato(coxinha);

        double valorPagoPeloCarlos = 150.00;
        pedidoDoCarlos.mostrarFatura(valorPagoPeloCarlos);
    }
}
