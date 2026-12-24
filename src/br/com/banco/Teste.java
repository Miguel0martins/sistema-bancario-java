package br.com.banco;

/**
 * Classe para testar a classe Conta
 * @author Miguel Martins
 * @version 1.0
 */
public class Teste {

    /**
     * Cria as contas e testa os métodos de depósito e saque.
     * @param args argumentos da linha de comando
     * @see Conta
     */
    public static void main(String[] args) {

        //objeto Conta em memoria
        Conta cc = new Conta();
        cc.depositar(50);
        cc.setAgencia(100);
        cc.setNumero(123);

        cc.depositar(1000);
        System.out.println(cc.getSaldo());

        Conta poupanca = new Conta(111, 222, 10000);

        poupanca.sacar(50);
        System.out.println(poupanca.getSaldo());
    }
}