package br.com.banco;

public class Conta {

    //atributos
    int agencia;
    int numero;
    double saldo;

    //Construtores
    public Conta(){}

    public Conta(int agencia, int numero, double saldo) {
        this.agencia = agencia;
        this.numero = numero;
        this.saldo = saldo;
    }

    //metedos
    public void depositar(double valor){
        this.saldo += valor;
    }

    public void sacar(double valor){
        this.saldo -= valor;
    }

    public double vereficarSaldo(){
        return this.saldo;
    }

}

