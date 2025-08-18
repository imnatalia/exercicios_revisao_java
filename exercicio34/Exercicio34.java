package exercicio34;

import exercicio34.clientes.*;
import exercicio34.contas.*;
import exercicio34.produtos.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Exercicio34 {
    private static final List<Cliente> clientes = new ArrayList<>();
    private static final List<ProdutoInvestimento> produtos = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        popularDadosIniciais();

        int opcao;
        do {
            exibirMenuPrincipal();
            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1:
                        gerenciarClientes();
                        break;
                    case 2:
                        gerenciarProdutos();
                        break;
                    case 3:
                        simularRendimentos();
                        break;
                    case 0:
                        System.out.println("Saindo do sistema...");
                        break;
                    default:
                        System.out.println("Opção inválida! Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Por favor, digite um número válido.");
                opcao = -1;
            }
        } while (opcao != 0);
    }

    private static void exibirMenuPrincipal() {
        System.out.println("\n--- VcRiquinho Investimentos ---");
        System.out.println("1. Gerenciar Clientes");
        System.out.println("2. Gerenciar Produtos");
        System.out.println("3. Simular Rendimentos e Taxas");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    // --- GERENCIAMENTO DE CLIENTES ---
    private static void gerenciarClientes() {
        int opcao;
        do {
            System.out.println("\n--- Gerenciar Clientes ---");
            System.out.println("1. Cadastrar Novo Cliente");
            System.out.println("2. Consultar Cliente");
            System.out.println("3. Listar Todos os Clientes");
            System.out.println("4. Atualizar Cliente");
            System.out.println("5. Remover Cliente");
            System.out.println("6. Adicionar Conta a Cliente Existente");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            
            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1: cadastrarCliente(); break;
                    case 2: consultarCliente(); break;
                    case 3: listarClientes(); break;
                    case 4: atualizarCliente(); break;
                    case 5: removerCliente(); break;
                    case 6: adicionarContaCliente(); break;
                    case 0: break;
                    default: System.out.println("Opção inválida!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Por favor, digite um número válido.");
                opcao = -1;
            }
        } while (opcao != 0);
    }

    private static void adicionarContaCliente() {
        System.out.println("\n--- Adicionar Nova Conta ---");
        System.out.print("Digite o CPF/CNPJ do cliente: ");
        String id = scanner.nextLine();

        Optional<Cliente> clienteOpt = buscarClientePorId(id);
        if (!clienteOpt.isPresent()) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        Cliente cliente = clienteOpt.get();

        System.out.println("Selecione o tipo da nova conta:");
        System.out.println("1. Conta Corrente");
        System.out.println("2. Conta CDI");
        System.out.println("3. Conta de Investimento Automático");
        System.out.print("Opção: ");
        int tipoConta = Integer.parseInt(scanner.nextLine());

        System.out.print("Digite o saldo inicial da nova conta: R$ ");
        double saldoInicial = Double.parseDouble(scanner.nextLine());

        Conta novaConta = null;
        switch (tipoConta) {
            case 1:
                novaConta = new ContaCorrente(saldoInicial);
                break;
            case 2:
                novaConta = new ContaCDI(saldoInicial);
                break;
            case 3:
                ContaInvestimentoAutomatico contaInv = new ContaInvestimentoAutomatico(saldoInicial);
                System.out.println("Deseja associar um produto de investimento a esta conta agora? (S/N)");
                if (scanner.nextLine().equalsIgnoreCase("S")) {
                    listarProdutos();
                    System.out.print("Digite o nome do produto a ser associado: ");
                    String nomeProduto = scanner.nextLine();
                    Optional<ProdutoInvestimento> produtoOpt = produtos.stream()
                            .filter(p -> p.getNome().equalsIgnoreCase(nomeProduto))
                            .findFirst();
                    if(produtoOpt.isPresent()) {
                        contaInv.adicionarProduto(produtoOpt.get());
                        System.out.println("Produto associado com sucesso!");
                    } else {
                        System.out.println("Produto não encontrado. A conta será criada sem produtos.");
                    }
                }
                novaConta = contaInv;
                break;
            default:
                System.out.println("Tipo de conta inválido!");
                return;
        }

        cliente.adicionarConta(novaConta);
        System.out.printf("Nova conta do tipo '%s' adicionada com sucesso ao cliente %s.\n",
                novaConta.getTipo(), cliente.getNome());
    }

    private static void cadastrarCliente() {
        System.out.println("\n--- Cadastro de Cliente ---");
        System.out.print("Tipo de cliente (PF para Pessoa Física, PJ para Pessoa Jurídica): ");
        String tipo = scanner.nextLine();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("E-mail: ");
        String email = scanner.nextLine();

        Cliente novoCliente;
        if (tipo.equalsIgnoreCase("PF")) {
            System.out.print("CPF: ");
            String cpf = scanner.nextLine();
            novoCliente = new PessoaFisica(nome, email, cpf);
        } else if (tipo.equalsIgnoreCase("PJ")) {
            System.out.print("CNPJ: ");
            String cnpj = scanner.nextLine();
            novoCliente = new PessoaJuridica(nome, email, cnpj);
        } else {
            System.out.println("Tipo de cliente inválido!");
            return;
        }

        System.out.print("É obrigatório cadastrar uma conta inicial. Saldo inicial para a Conta Corrente: R$ ");
        double saldoInicial = Double.parseDouble(scanner.nextLine());
        novoCliente.adicionarConta(new ContaCorrente(saldoInicial));

        clientes.add(novoCliente);
        System.out.println("Cliente cadastrado com sucesso!");
    }
    
    private static Optional<Cliente> buscarClientePorId(String id) {
        return clientes.stream()
                       .filter(c -> c.getIdentificador().equals(id))
                       .findFirst();
    }

    private static void consultarCliente() {
        System.out.print("\nDigite o CPF/CNPJ do cliente para consulta: ");
        String id = scanner.nextLine();
        
        Optional<Cliente> clienteOpt = buscarClientePorId(id);
        if (clienteOpt.isPresent()) {
            Cliente cliente = clienteOpt.get();
            System.out.println("\n--- Dados do Cliente ---");
            System.out.println("Nome: " + cliente.getNome());
            System.out.println("Identificador: " + cliente.getIdentificador());
            System.out.println("Contas:");
            cliente.getContas().forEach(conta -> 
                System.out.printf("  - Nº %d (%s) - Saldo: R$ %.2f\n", 
                                  conta.getNumeroConta(), conta.getTipo(), conta.getSaldo())
            );
        } else {
            System.out.println("Cliente não encontrado.");
        }
    }

    private static void listarClientes() {
        System.out.println("\n--- Lista de Clientes Cadastrados ---");
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        for (Cliente cliente : clientes) {
            String tipo = (cliente instanceof PessoaFisica) ? "Pessoa Física" : "Pessoa Jurídica";
            System.out.printf("Nome: %s | Identificador: %s | Tipo: %s\n",
                              cliente.getNome(), cliente.getIdentificador(), tipo);
        }
    }

    private static void atualizarCliente() {
        System.out.print("\nDigite o CPF/CNPJ do cliente para atualizar: ");
        String id = scanner.nextLine();

        Optional<Cliente> clienteOpt = buscarClientePorId(id);
        if (clienteOpt.isPresent()) {
            Cliente cliente = clienteOpt.get();
            System.out.print("Novo nome (deixe em branco para manter o atual: " + cliente.getNome() + "): ");
            String novoNome = scanner.nextLine();
            if (!novoNome.trim().isEmpty()) {
                cliente.setNome(novoNome);
                System.out.println("Nome atualizado: " + cliente.getNome());
            }
            System.out.print("Novo email (deixe em branco para manter o atual: " + cliente.getEmail() + "): ");
            String novoEmail = scanner.nextLine();
            if (!novoEmail.trim().isEmpty()) {
                cliente.setEmail(novoEmail);
                System.out.println("Email atualizado: " + cliente.getEmail());
            }
            System.out.println("Cliente atualizado com sucesso!");

        } else {
            System.out.println("Cliente não encontrado.");
        }
    }

    private static void removerCliente() {
        System.out.print("\nDigite o CPF/CNPJ do cliente para remover: ");
        String id = scanner.nextLine();
        
        boolean removido = clientes.removeIf(c -> c.getIdentificador().equals(id));
        
        if (removido) {
            System.out.println("Cliente removido com sucesso!");
        } else {
            System.out.println("Cliente não encontrado.");
        }
    }

    // --- GERENCIAMENTO DE PRODUTOS ---
    private static void gerenciarProdutos() {
        int opcao;
        do {
            System.out.println("\n--- Gerenciar Produtos de Investimento ---");
            System.out.println("1. Cadastrar Novo Produto");
            System.out.println("2. Listar Todos os Produtos");
            System.out.println("3. Remover Produto");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch(opcao) {
                    case 1: cadastrarProduto(); break;
                    case 2: listarProdutos(); break;
                    case 3: removerProduto(); break;
                    case 0: break;
                    default: System.out.println("Opção inválida!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Por favor, digite um número válido.");
                opcao = -1;
            }
        } while (opcao != 0);
    }

    private static void cadastrarProduto() {
        System.out.println("\n--- Cadastro de Produto ---");
        System.out.print("Tipo de produto (RF para Renda Fixa, RV para Renda Variável): ");
        String tipo = scanner.nextLine();
        System.out.print("Nome do produto: ");
        String nome = scanner.nextLine();
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        ProdutoInvestimento novoProduto;
        if (tipo.equalsIgnoreCase("RF")) {
            System.out.print("Rendimento mensal (ex: 0.01 para 1%): ");
            double rendimento = Double.parseDouble(scanner.nextLine());
            System.out.print("Período de carência em dias: ");
            int carencia = Integer.parseInt(scanner.nextLine());
            novoProduto = new RendaFixa(nome, descricao, rendimento, carencia);
        } else if (tipo.equalsIgnoreCase("RV")) {
            System.out.print("Rendimento mensal esperado (ex: 0.03 para 3%): ");
            double rendimento = Double.parseDouble(scanner.nextLine());
            novoProduto = new RendaVariavel(nome, descricao, rendimento);
        } else {
            System.out.println("Tipo de produto inválido!");
            return;
        }
        produtos.add(novoProduto);
        System.out.println("Produto cadastrado com sucesso!");
    }

    private static void listarProdutos() {
        System.out.println("\n--- Lista de Produtos Cadastrados ---");
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        produtos.forEach(System.out::println);
    }
    
    private static void removerProduto() {
        System.out.print("\nDigite o nome do produto para remover: ");
        String nome = scanner.nextLine();
        
        boolean removido = produtos.removeIf(p -> p.getNome().equalsIgnoreCase(nome));

        if (removido) {
            System.out.println("Produto removido com sucesso!");
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    private static void simularRendimentos() {
        System.out.println("\n--- Simulação de Rendimentos ---");
        System.out.print("Digite o CPF/CNPJ do cliente: ");
        String identificador = scanner.nextLine();
        
        Optional<Cliente> clienteOpt = buscarClientePorId(identificador);
        
        if (!clienteOpt.isPresent()) {
            System.out.println("Cliente não encontrado!");
            return;
        }
        Cliente clienteSelecionado = clienteOpt.get();

        System.out.print("Digite o período para simulação (30, 60, 90 ou 180 dias): ");
        int dias = Integer.parseInt(scanner.nextLine());
        
        System.out.println("\n--- Resultado da Simulação para " + clienteSelecionado.getNome() + " ---");
        
        double totalRendimentos = 0;
        double totalTaxas = 0;
        
        for (Conta conta : clienteSelecionado.getContas()) {
            double rendimentoConta = conta.calcularRendimento(dias);
            double taxaConta = conta.calcularTaxaServico(dias, clienteSelecionado);
            
            totalRendimentos += rendimentoConta;
            totalTaxas += taxaConta;
            
            System.out.printf("Conta %d (%s) - Saldo: R$ %.2f\n", conta.getNumeroConta(), conta.getTipo(), conta.getSaldo());
            System.out.printf("  - Rendimento Bruto no período: R$ %.2f\n", rendimentoConta);
            System.out.printf("  - Taxa de Serviço no período: R$ %.2f\n", taxaConta);
        }
        
        System.out.println("------------------------------------");
        System.out.printf("Total de Rendimentos do Cliente: R$ %.2f\n", totalRendimentos);
        System.out.printf("Total de Taxas de Serviço: R$ %.2f\n", totalTaxas);
    }

    private static void popularDadosIniciais() {
        ProdutoInvestimento cdbFacil = new RendaFixa("CDB Fácil", "CDB com liquidez diária", 0.011, 30);
        ProdutoInvestimento acoesPetro = new RendaVariavel("Ações Petro", "Ações da Petrobras", 0.03);
        produtos.add(cdbFacil);
        produtos.add(acoesPetro);

        PessoaFisica joao = new PessoaFisica("João Silva", "joao@email.com", "111.222.333-44");
        joao.adicionarConta(new ContaCorrente(1500.0));
        ContaInvestimentoAutomatico contaInvJoao = new ContaInvestimentoAutomatico(10000.0);
        contaInvJoao.adicionarProduto(acoesPetro);
        joao.adicionarConta(contaInvJoao);
        clientes.add(joao);

        PessoaJuridica empresaX = new PessoaJuridica("Empresa X Soluções", "contato@empresax.com", "12.345.678/0001-99");
        empresaX.adicionarConta(new ContaCDI(50000.0));
        ContaInvestimentoAutomatico contaInvEmpresa = new ContaInvestimentoAutomatico(200000.0);
        contaInvEmpresa.adicionarProduto(cdbFacil);
        empresaX.adicionarConta(contaInvEmpresa);
        clientes.add(empresaX);
        
        System.out.println("Dados iniciais populados com sucesso.");
    }
}