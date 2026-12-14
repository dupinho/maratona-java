package academy.devdojo.maratonajava.introducao;

public class Aula06EstruturasdeRepeticao04{
    // Dado o valor de  um carro, descubra em quantas vezes ele pode ser parcelado
    // Condição = vlParcela >= 1000
    public static void main(String[] args){
        double vlTotal = 30000D;

        for(int qtParcela = 1; qtParcela <= vlTotal; qtParcela++){
            double vlParcela = vlTotal / qtParcela;
            if(vlParcela < 1000){
                continue;
            }

            System.out.println("Parcela " + qtParcela + " R$ " + vlParcela);
        }
    }
}
