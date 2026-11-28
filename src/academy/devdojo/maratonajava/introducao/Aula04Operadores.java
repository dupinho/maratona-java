package academy.devdojo.maratonajava.introducao;

public class Aula04Operadores {
    public static void main(String[] args) {
        // + - / *
        int num1 = 10;
        int num2 = 20;
        double resultado = num1 / (double) num2;

        System.out.println(resultado);

        // %
        int resto = 20 % 2;
        System.out.println(resto);

        // < > <= >= != ==
        boolean isDezMaiorQueVinte = 10 > 20;
        boolean isDezMenorQueVinte = 10 < 20;
        boolean isDezIgualVinte = 10 == 20;
        boolean isDezIgualDez = 10 == 10;
        boolean isDezDiferenteDez = 10 != 10;
        System.out.println("isDezMaiorQueVinte: " + isDezMaiorQueVinte);
        System.out.println("isDezMenorQueVinte: "  + isDezMenorQueVinte );
        System.out.println("isDezIgualVinte:  " + isDezIgualVinte);
        System.out.println("isDezIgualDez: " + isDezIgualDez);
        System.out.println("isDezDiferenteDez: " + isDezDiferenteDez);

        // && (AND) || OR !
        int idade = 25;
        double salario = 3500F;
        boolean isDentroDaLeiMaiorQueTrinta = idade >= 30 && salario >= 4612;
        boolean isDentroDaLeiMenorQueTrinta = idade < 30 && salario > 3381;

        System.out.println("isDentroDaLeiMaiorQueTrinta: " + isDentroDaLeiMaiorQueTrinta);
        System.out.println("isDentroDaLeiMenorQueTrinta: " + isDentroDaLeiMenorQueTrinta);

        double vlTotalContaCorrente = 200;
        double vlTotalContaPoupanca = 10000;
        float vlPlaystation = 5000F;
        boolean isPlaystationCincoCompraver = vlTotalContaCorrente > vlPlaystation || vlTotalContaPoupanca > vlPlaystation;

        System.out.println("isPlaystationCincoCompraver: " +  isPlaystationCincoCompraver);

        // = += -= *= /= %=
        double bonus = 1800;
        bonus +=  1000; // bonus = bonus + 1000
        bonus -=  1000; // bonus = bonus - 1000
        bonus *=  2; // bonus = bonus * 2
        bonus /=  2; // bonus = bonus / 2
        bonus %=  2; // bonus = bonus % 2
        System.out.println(bonus);

        // Auto incremento ++ --
        int contador = 0;
        contador += 1;
        contador++;
        ++contador;
        contador--;
        --contador;
        int contador2 = 0;

        System.out.println(++contador2);
        System.out.println(contador2);
    }
}
