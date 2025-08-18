package exercicio35.model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String nomeCliente;
    private double taxaServico;
    private List<Prato> itensConsumidos;

    public Pedido(String nomeCliente, double taxaServico) {
        this.nomeCliente = nomeCliente;
        this.taxaServico = taxaServico;
        this.itensConsumidos = new ArrayList<>();
    }

    public void adicionarPrato(Prato prato) {
        this.itensConsumidos.add(prato);
    }

    public double calcularTotal() {
        double subtotal = 0;
        for (Prato item : itensConsumidos) {
            subtotal += item.calcularPreco();
        }
        double valorTaxa = subtotal * taxaServico;
        return subtotal + valorTaxa;
    }

    public void mostrarFatura(double valorRecebido) {
        System.out.println("\n===== Lanchonete Quase Três Lanches =====");
        System.out.println("Cliente: " + this.nomeCliente);
        System.out.println("-----------------------------------------");
        System.out.println("Itens Consumidos:");

        double subtotal = 0;
        for (Prato item : itensConsumidos) {
            subtotal += item.calcularPreco();
            System.out.printf("- %-30s R$ %6.2f\n", item.toString(), item.calcularPreco());
        }

        double valorTaxa = subtotal * this.taxaServico;
        double totalAPagar = subtotal + valorTaxa;
        double troco = valorRecebido - totalAPagar;

        System.out.println("-----------------------------------------");
        System.out.printf("Subtotal:                            R$ %6.2f\n", subtotal);
        System.out.printf("Taxa de Serviço (%.0f%%):             R$ %6.2f\n", this.taxaServico * 100, valorTaxa);
        System.out.printf("Total a Pagar:                       R$ %6.2f\n", totalAPagar);
        System.out.println("-----------------------------------------");
        System.out.printf("Valor Recebido:                      R$ %6.2f\n", valorRecebido);
        System.out.printf("Troco:                               R$ %6.2f\n", troco);
        System.out.println("=========================================");
    }
}