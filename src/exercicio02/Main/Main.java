package exercicio02.Main;

import exercicio02.Conta.Conta;
import exercicio02.ContaCorrente.ContaCorrente;
import exercicio02.ContaPoupanca.ContaPoupanca;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        ArrayList<Conta>lista = new ArrayList<>();
        lista.add(new ContaCorrente(1,200,1000));
        lista.add(new ContaPoupanca(2,200,0.5));

        for(Conta e: lista){
            System.out.println(e.getSaldoDisponivel());
        }
    }
}
