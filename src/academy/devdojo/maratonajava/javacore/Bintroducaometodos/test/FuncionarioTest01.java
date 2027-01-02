package academy.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Funcionario;

public class FuncionarioTest01{
    public static void main(String[] args){
        Funcionario funcionario = new Funcionario();

        funcionario.nome = "Sanji";
        funcionario.idade = 21;
        funcionario.salario = new double[]{987.90, 2000, 1250.98};

        funcionario.imprimaSalario();
    }
}
