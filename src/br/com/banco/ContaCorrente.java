package br.com.banco;

/**
 * Classe que abstrai uma Conta Corrente
 * @author Miguel Martins
 * @version 1.0
 * @see Conta
 */

    public class ContaCorrente extends Conta {
        private String tipo;private double chequeEspecial;
    private double cequeEspecial;

    /**
     * Construtor com parâmetros para inicializar a conta.
     *
     * @param agencia número da agência
     * @param numero  número da conta
     * @param saldo   saldo inicial da conta
     */
    public ContaCorrente(int agencia, int numero, double saldo) {
        super(agencia, numero, saldo);
    }

    /**
     * Obtém o valor do cheque especial.
     * @return valor do cheque especial
     */
    public double getCequeEspecial() {
        return cequeEspecial;
    }

    /**
     * Altera o valor do cheque especial.
     * @param cequeEspecial o valor que será atribuído
     * @see #getCequeEspecial()
     */
    public void setCequeEspecial(double cequeEspecial) {
        this.cequeEspecial = cequeEspecial;
    }

    /**
     * Obtém o tipo da conta.
     * @return tipo da conta
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Altera o tipo da conta.
     * @param tipo o tipo que será atribuído
     * @see #getTipo()
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getSaldoDisponivel() {
        return super.getSaldo() + cequeEspecial;
    }

public void sac(double valor){
        valor += 10;
        super.sacar(valor);
    }
}