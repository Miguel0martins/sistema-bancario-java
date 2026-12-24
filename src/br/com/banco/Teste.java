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

        Conta conta = new Conta(123,321,1000);
        ContaCorrente cc = new ContaCorrente(10, 10, 2000);

        ContaCorrente c1 = (ContaCorrente) cc;

        if(conta instanceof ContaCorrente){
            ContaCorrente c2 = (ContaCorrente) conta;
        }
    }
}