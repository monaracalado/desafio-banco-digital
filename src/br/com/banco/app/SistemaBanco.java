package br.com.banco.app;

import br.com.banco.model.Banco;
import br.com.banco.model.Cliente;
import br.com.banco.model.Conta;
import br.com.banco.service.ContaService;

import java.util.List;
import java.util.Scanner;

public class SistemaBanco {

    private final Scanner scanner = new Scanner(System.in);
    private final Banco banco = new Banco();
    private final ContaService contaService = new ContaService(banco);

    public void Iniciar(){
        int opcao = -1;

        System.out.println("\n***** Boas vindas ao Banco Bacana *****");

        while (opcao != 0) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Criar conta corrente");
            System.out.println("2 - Criar conta poupança");
            System.out.println("3 - Sacar");
            System.out.println("4 - Depositar");
            System.out.println("5 - Transferir");
            System.out.println("6 - Listar contas");
            System.out.println("7 - Excluir conta");
            System.out.println("8 - Buscar conta por nome");
            System.out.println("9 - Mostrar saldo");
            System.out.println("0 - Sair");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1 -> criarContaCorrente();
                case 2 -> criarContaPoupanca();
                case 3 -> sacar();
                case 4 -> depositar();
                case 5 -> transferir();
                case 6 -> contaService.listarContas();
                case 7 -> removerConta();
                case 8 -> buscarContaPorNome();
                case 9 -> mostrarSaldo();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }
        }
    }

    private Cliente criarCliente(){
        System.out.println("Digite seu primeiro nome: ");
        String nome = scanner.next();

        System.out.println("Digite seu CPF: ");
        int cpf = scanner.nextInt();

        return new Cliente(nome,cpf);
    }

    private void criarContaCorrente(){
        Cliente cliente = criarCliente();
        contaService.criarContaCorrente(cliente);
        System.out.println("Conta corrente criada!");
    }

    private void criarContaPoupanca(){
        Cliente cliente = criarCliente();
        contaService.criarContaPoupanca(cliente);
        System.out.println("Conta poupança criada!");
    }

    private void sacar(){
        System.out.println("Número da conta:");
        int numero = scanner.nextInt();

        System.out.println("Valor do saque:");
        double valor = scanner.nextDouble();

        if (!contaService.sacar(numero, valor)) {
            System.out.println("Conta não encontrada!");
        }
    }

    private void depositar(){
        System.out.println("Número da conta:");
        int numero = scanner.nextInt();

        System.out.println("Valor do depósito:");
        double valor = scanner.nextDouble();

        if (!contaService.depositar(numero, valor)){
            System.out.println("Conta não encontrada!");
        }
    }

    private void transferir(){
        System.out.println("Número da conta origem:");
        int origem = scanner.nextInt();

        System.out.println("Número da conta destino:");
        int destino = scanner.nextInt();

        System.out.println("Valor da transferência:");
        double valor = scanner.nextDouble();

        if (!contaService.transferir(origem, destino, valor)) {
            System.out.println("Erro na transferência!");
        }
    }

    private void removerConta() {
        System.out.println("Número da conta:");
        int numero = scanner.nextInt();

        if (contaService.removerConta(numero)) {
            System.out.println("Conta removida com sucesso!");
        } else {
            System.out.println("Conta não encontrada!");
        }
    }

    private void buscarContaPorNome() {
        System.out.println("Digite o nome do titular:");
        String nome = scanner.next();

        List<Conta> resultados = contaService.buscarPorNome(nome);

        if (resultados.isEmpty()) {
            System.out.println("Nenhuma conta encontrada.");
        } else {
            resultados.forEach(System.out::println);
        }
    }

    private void mostrarSaldo(){
        System.out.println("Digite o numero da conta: ");
        int numero = scanner.nextInt();

        Double saldo = contaService.mostrarSaldo(numero);

        if (saldo == null){
            System.out.println("Conta não encontrada!");
        }else {
            System.out.printf("Saldo atual: R$ %.2f%n", saldo);
        }
    }
}
