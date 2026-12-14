package academy.devdojo.maratonajava.introducao;

public class Aula06EstruturasdeRepeticao03{
    // Imprima os primeiros 25 números de um dado valor. Por exemplo, 50.
    public static void main(String[] args) {
        int vlMax = 50;
        for(int i = 0; i <= vlMax; i++){
            if(i > 25){
                break;
            }
            System.out.println(i);
        }

        System.out.println("Fora do for!!!!");
    }
}
