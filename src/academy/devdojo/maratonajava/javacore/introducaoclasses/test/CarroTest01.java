package academy.devdojo.maratonajava.javacore.introducaoclasses.test;

import academy.devdojo.maratonajava.javacore.introducaoclasses.dominio.Carro;

public class CarroTest01{
    public static void main(String[] args){
        Carro carro = new Carro();
        Carro carro2 = new Carro();

        carro.marca = "Audi";
        carro.modelo = "Q3";
        carro.ano = 2021;

        carro2.marca = "BMW";
        carro2.modelo = "M3 Competition";
        carro2.ano = 2022;

        System.out.println("Carro 01: " + carro.marca + " " + carro.modelo + "\nAno:" + carro.ano);
        System.out.println("Carro 02: " + carro2.marca + " " + carro2.modelo + "\nAno:" + carro2.ano);
    }
}
