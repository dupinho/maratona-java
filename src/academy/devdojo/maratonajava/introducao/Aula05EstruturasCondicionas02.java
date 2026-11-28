package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionas02{
    public static void main(String[] args) {
        // idade < 15 categoria infantil
        // idade >= 15 && idade < 18 categoria juvenil
        // idade >= 18 categoria adulto

        int idade = 20;
        String categoria;

        if(idade < 15){
            categoria = "categoria junior";
        } else if(idade >=  15 && idade < 18){
            categoria = "categoria juvenil";
        } else{
            categoria = "categoria adulto";
        }

        System.out.println(categoria);
    }
}
