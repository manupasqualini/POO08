package Exercicio_1;

public class Moto extends Veiculo {
    private int cilindradas;

    public Moto (String placa, String marca, int cilidradas){
        super(placa,marca);
        this.cilindradas = cilidradas;
    }

    @Override
    public String toString() {
        return super.toString()+ "\nCilindradas: "+cilindradas;
    }
}
