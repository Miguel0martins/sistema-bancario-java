package br.com.banco;

import java.io.Serializable;

/**
 * Classe que abstrai uma Conta Bancária
 * @author Miguel Martins
 * @version 1.0
 */
public class Conta implements Serializable {

    private static final long serialVersionUID = 1L;
    private int agencia;
    private int numero;
    private double saldo;


    /**
     * Obtém o saldo da conta.
     * @return valor do saldo da conta
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Obtém o número da conta.
     * @return valor do número da conta
     */
    public int getNumero() {
        return numero;
    }

    /**
     * Altera o número da conta.
     * @param numero o número que será atribuído
     * @see #getNumero()
     */
    public void setNumero(int numero) {
        this.numero = numero;
    }

    /**
     * Obtém a agência da conta.
     * @return valor da agência da conta
     */
    public int getAgencia() {
        return agencia;
    }

    /**
     * Altera a agência da conta.
     * @param agencia a agência que será atribuída
     * @see #getAgencia()
     */
    public void setAgencia(int agencia) {
        this.agencia = agencia;
    }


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
    public double getSaldoAtual() {
        return this.saldo;
    }
}