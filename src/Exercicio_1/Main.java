package Exercicio_1;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        ArrayList <Veiculo> lista = new ArrayList<>();
        lista.add(new Carro("123","BYD",4));
        lista.add(new Carro("345","GEELY",2));
        lista.add(new Moto("678","TESLA",1200));

        for (Veiculo e: lista){
            System.out.println(e);
        }

    }
}
