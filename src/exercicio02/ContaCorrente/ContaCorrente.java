package exercicio02.ContaCorrente;

import exercicio02.Conta.Conta;

public class ContaCorrente extends Conta {
    private double limite;

    public ContaCorrente(int numero, double saldo, double limite) {
        super(numero, saldo);
        this.limite = limite;
    }

    @Override
    public double getSaldoDisponivel() {
        return super.getSaldoDisponivel()+limite;
    }
}
