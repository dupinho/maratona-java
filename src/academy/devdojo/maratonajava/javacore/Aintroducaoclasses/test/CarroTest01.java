package academy.devdojo.maratonajava.javacore.Aintroducaoclasses.test;

import academy.devdojo.maratonajava.javacore.Aintroducaoclasses.dominio.Carro;

public class CarroTest01{
    public static void main(String[] args){
        Carro carro = new Carro(); // No exercicio da aula ele fala para fazer só 2, porém eu quis fazer mais, pq sim
        Carro carro2 = new Carro(); // Ele tbm fala para fazer somente marca, modelo e ano, eu adicionei por conta propria a cor e quilometragem
        Carro carro3 = new Carro();

        carro.marca = "Audi";
        carro.modelo = "Q3";
        carro.ano = 2021;

        carro.cor = "Cinza";
        carro.km = 50000;

        carro2.marca = "BMW";
        carro2.modelo = "M3 Competition";
        carro2.ano = 2022;

        carro2.cor = "Preto";
        carro2.km = 18000;

        carro3.marca = "Mercedes-Benz";
        carro3.modelo = "C300";
        carro3.ano = 2024;

        carro3.cor = "Azul-marinho";
        carro3.km = 20000;

        System.out.println("Carro 01: " + carro.marca + " " + carro.modelo + " " + carro.cor + "\nAno:" + carro.ano + "\nQuilometragem: " + carro.km);
        System.out.println("\nCarro 02: " + carro2.marca + " " + carro2.modelo + " " + carro2.cor + "\nAno:" + carro2.ano + "\nQuilometragem: " + carro2.km);
        System.out.println("\nCarro 03: " + carro3.marca + " " + carro3.modelo + " " + carro3.cor + "\nAno:" + carro3.ano + "\nQuilometragem: " + carro3.km);
    }
}
