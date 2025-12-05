package br.com.banco.model;

import java.util.ArrayList;
import java.util.List;

public class Banco {
//    private Cliente cliente;
    private final List<Conta> contas = new ArrayList<>();

    public void adicionarConta(Conta conta){
        contas.add(conta);
    }

    public void removerConta(Conta conta){
        contas.remove(conta);
    }

    public Conta buscarConta(int numero){
        return contas.stream()
                .filter(c -> c.getNumero() == numero)
                .findFirst()
                .orElse(null);
    }

    public List<Conta> buscarPorNome(String nome){
        return contas.stream()
                .filter(c -> c.getCliente().getNome().equalsIgnoreCase(nome)).toList();
    }

    public void listarContas(){
        if (contas.isEmpty()){
            System.out.println("nenhuma conta cadastrada!");
            return;
        }

        System.out.println("=== Lista de Contas ===");
        contas.forEach(conta -> {
            System.out.println(conta);
            System.out.println("---------------------------------------------------");
        });

    }
}
