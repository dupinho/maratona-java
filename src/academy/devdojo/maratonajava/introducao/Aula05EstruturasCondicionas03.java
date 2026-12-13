package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionas03{
    public static void main(String[] args){
        // Doar se salario > 5000
        double salario = 6000D;
        String mensagem = "Eu vou doar 500 pro DevDojo";
        String mensagemNaoDoar = "Ainda não tenho condições, mas vou ter!";
        String resultado = (salario > 5000) ? mensagem : mensagemNaoDoar;

        System.out.println(resultado);
    }
}
