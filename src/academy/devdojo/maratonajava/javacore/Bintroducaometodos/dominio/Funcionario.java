package academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio;

public class Funcionario{
    public String nome;
    public int idade;
    public double[] salario;

    public void imprimaSalario(){
        System.out.println(this.nome);
        System.out.println(this.idade);

        if(salario != null){
            for(double salarios : salario){
                System.out.print(salarios + " ");
            }
        }

        mediaSalario();
    }

    public void mediaSalario(){
        if(salario == null) return;

        double media = 0;

        for(double salarios : salario){
            media += salarios;
        }

        media /= salario.length;

        System.out.println("\nA média salarial é de: " + media);
    }
}