package br.com.banco;

public class Teste {
    public static void main(String[] args) {

        //objeto Conta em memoria
        Conta cc = new Conta();
        cc.saldo = 100;
        cc.agencia = 486;
        cc.numero = 12345;

        cc.depositar(1000);
        System.out.println(cc.vereficarSaldo());

        Conta poupanca = new Conta(111, 222, 10000);

        poupanca.sacar(50);
        System.out.println(poupanca.vereficarSaldo());

        Conta cc2 = null;

        if(cc2 != null){
            cc2.depositar(500);
        }

    }
}
