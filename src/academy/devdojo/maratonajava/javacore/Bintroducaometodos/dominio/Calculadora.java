package academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio;

public class Calculadora{
    // se tiver void no metodo, quer dizer que nao tem retorno

    // retorno != saida

    public void somaDoisNumero(){
        System.out.println(10 + 10);
    }

    public void subtraiDoisNumero(){
        System.out.println(21 - 2);
    }

    public void multiplicaDoisNumero(int num1, float num2){
        System.out.println(num1 * num2);
    }

    public double divideDoisNumeros(double num1, double num2){
        if(num1 == 0 || num2 == 0){
            return 0;
        }
        return (int) (num1 / num2);
    }

    public double divideDoisNumeros02(double num1, double num2){
        if(num1 != 0 || num2 != 0){
            return num1 / num2;
        }
        else{
            System.out.println("Não existe divisão por zero");
            return 0;
        }
    }

    public void imprimeDivisaoDeDoisNumeros(double num1, double num2){
        if(num1 == 0 || num2 == 0){
            System.out.println("Não existe divisão por zero");
            return;
        }
        System.out.println(num1 / num2);
    }

    public void alteraDoisNumeros(int numero1, int numero2){
        numero1 = 99;
        numero2 = 33;

        System.out.println("Dentro do alterandoDoisNUmeros");
        System.out.println("num1 = " + numero1);
        System.out.println("num2 = " + numero2);
    }

    public void somaArray(int[] numeros){
        int soma = 0;
        for(int num : numeros){
            soma += num;
        }

        System.out.println(soma);
    }

    public void somaVarArgs(int... numeros){
        // se tiver o VarArgs(...) não pode ter nenhum tipo de atributo a depois dele
        // porém ele pode ter outro atibuto antes, o importante é ele ser o ultimo
        int soma = 0;
        for(int num : numeros){
            soma += num;
        }

        System.out.println(soma);
    }
}