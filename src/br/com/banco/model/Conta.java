package br.com.banco.model;

public class Conta implements IConta {

    private static final int AGENCIA_PADRAO = 1;
    private static int SEQUENCIAL = 1;

    protected double saldo;
    protected int agencia;
    protected int numero;
    protected Cliente cliente;

    public Conta(Cliente cliente) {
        this.agencia = AGENCIA_PADRAO;
        this.numero = SEQUENCIAL++;
        this.cliente = cliente;
    }

    @Override
    public void sacar(double valor) {
        if (saldo < valor){
            System.out.println("Saldo insuficiente!");
            return;
        }
        saldo -= valor;
        System.out.printf("Saque de R$%s realizado!", valor);
    }

    @Override
    public void depositar(double valor) {
        saldo += valor;
        System.out.printf("Deposito de R$%s realizado!", valor);

    }

    @Override
    public void transferir(double valor, Conta contaDestino) {
        if (saldo < valor){
            System.out.println("Saldo insuficiente!");
            return;
        }
        sacar(valor);
        contaDestino.depositar(valor);
        System.out.printf("Transferência de R$%s realizada!", valor);
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getCliente(){
        return cliente;
    }

    private String getTipoConta(){ return this instanceof ContaCorrete ? "Conta corrente" : "Conta poupança";}

    @Override
    public String toString() {
        return String.format(
                "[%s] Titular: %s | Agência: %d | Conta: d",
                getTipoConta(), cliente.getNome(), agencia, numero);

    }
}
