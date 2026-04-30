package exercicio02.ContaPoupanca;

import exercicio02.Conta.Conta;

public class ContaPoupanca extends Conta {
    private double taxaRendimento;

    public ContaPoupanca(int numero, double saldo, double taxaRendimento) {
        super(numero, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public void aplicarRendimennto(){
        saldo+= saldo*taxaRendimento;
    }


}
