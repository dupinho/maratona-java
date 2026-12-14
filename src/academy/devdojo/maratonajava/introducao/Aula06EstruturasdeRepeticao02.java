package academy.devdojo.maratonajava.introducao;

public class Aula06EstruturasdeRepeticao02{
    public static void main(String[] args) {
        // Imprima todos oos números pares de 0 a 1000000
        for(int i = 0; i <= 1000000; i++){
            if(i % 2 == 0){
                System.out.println(i);
            }
            else{
                continue;
            }
        }
    }
}
