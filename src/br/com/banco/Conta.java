package br.com.banco;

/**
 * Classe que abstrai uma Conta Bancária
 * @author Miguel Martins
 * @version 1.0
 */
public class Conta {

    int agencia;
    int numero;
    double saldo;

    /**
     * Construtor padrão da classe Conta.
     */
    public Conta() {}

    /**
     * Construtor com parâmetros para inicializar a conta.
     * @param agencia número da agência
     * @param numero número da conta
     * @param saldo saldo inicial da conta
     */
    public Conta(int agencia, int numero, double saldo) {
        this.agencia = agencia;
        this.numero = numero;
        this.saldo = saldo;
    }

    /**
     * Acrescenta valor ao saldo da conta.
     * @param valor o valor que será depositado
     */
    public void depositar(double valor) {
        this.saldo += valor;
    }

    /**
     * Retira um valor do saldo da conta.
     * @param valor o valor que será sacado
     * @see #depositar(double)
     */
    public void sacar(double valor) {
        this.saldo -= valor;
    }

    /**
     * Verifica o saldo da conta.
     * @return valor do saldo da conta
     */
    public double vereficarSaldo() {
        return this.saldo;
    }
}
