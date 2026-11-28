package academy.devdojo.maratonajava.introducao;

/*
    Prática

    Crie variáveis para os campos descritos abaixo entre <> e imprima a seguinte mensagem;

    Eu <nm>, morando no endereço <endereco>,
    confirmo que recebi o sálario de <salario>, na data <dt>
*/

public class Aula03TiposPrimitivosExercicio{
    public static void main(String[] args){
        String nm = "Dybala";
        String endereco = "Rua Jacinto Pinto, 69";
        double salario = 5340.21;
        // dd/MM/aaaa
        String dt = "21/12/2026";

        System.out.println("Eu " + nm + ", morando no endereço " +  endereco + ", confirmo que recebi p sálario de " + salario + ", na data " + dt);
    }
}
