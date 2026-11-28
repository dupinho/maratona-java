package academy.devdojo.maratonajava.introducao;

public class Aula02TiposPrimitivos{
    public static void main(String[] args){
        // int, double, float, char, byte, short, long, boolean
        int idade = (int) 10000000000L;
        long numeroGrande = (long) 155.35;
        double salarioDouble = (float) 2500.0D;
        float salarioFloat = 2500;
        byte idadeByte = -128;
        short idadeShort = 32000;
        boolean verdadeiro = true;
        boolean falso = false;
        char caractere = '\u0041';
        String nome = "Goku";

        System.out.println("A idade é " + idade + " anos");
        System.out.println("char: " + caractere);
        System.out.println(salarioFloat);
        System.out.println(numeroGrande);
        System.out.println("Olá, eu sou " + nome);
    }
}
