package br.com.banco.service;

import br.com.banco.model.Banco;
import br.com.banco.model.Cliente;
import br.com.banco.model.Conta;
import br.com.banco.model.ContaCorrete;
import br.com.banco.model.ContaPoupanca;

import java.util.List;

public class ContaService {

    private final Banco banco;

    public ContaService(Banco banco) {
        this.banco = banco;
    }

    public void criarContaCorrente(Cliente cliente){
        Conta conta = new ContaCorrete(cliente);
        banco.adicionarConta(conta);
    }

    public void criarContaPoupanca(Cliente cliente){
        Conta conta = new ContaPoupanca(cliente);
        banco.adicionarConta(conta);
    }

    public boolean removerConta(int numero){
        Conta conta = banco.buscarConta(numero);
        if (conta != null){
            banco.removerConta(conta);
            return true;
        }
        return false;
    }

    public boolean sacar(int numero, double valor){
        Conta conta = banco.buscarConta(numero);
        if (conta!=null){
            conta.sacar(valor);
            return true;
        }
        return false;
    }

    public boolean depositar(int numero, double valor){
        Conta conta = banco.buscarConta(numero);
        if (conta != null){
            conta.depositar(valor);
            return true;
        }
        return false;
    }

    public boolean transferir(int origemNumero, int destinoNumero, double valor){
        Conta contaOrigem = banco.buscarConta(origemNumero);
        Conta contaDestino = banco.buscarConta(destinoNumero);

        if (contaOrigem != null && contaDestino != null){
            contaOrigem.transferir(valor, contaDestino);
            return true;
        }
        return false;
    }

    public List<Conta> buscarPorNome(String nome){
        return banco.buscarPorNome(nome);
    }

    public void listarContas(){
        banco.listarContas();
    }

    public Double mostrarSaldo(int numero){
        Conta conta = banco.buscarConta(numero);

        if (conta != null){
            return conta.getSaldo();
        }
        return null;
    }
}
