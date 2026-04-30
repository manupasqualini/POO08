package exercicio02.Conta;

public class Conta {
    protected int numero;
    protected double saldo;

    public Conta(int numero, double saldo) {
        this.numero = numero;
        this.saldo = saldo;
    }

    public void depoistar(double valor){
        saldo += valor;
    }

    public double getSaldoDisponivel(){

        return saldo;
    }
}
