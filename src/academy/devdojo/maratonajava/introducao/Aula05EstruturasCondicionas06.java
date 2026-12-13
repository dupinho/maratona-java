package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionas06{
    public static void main(String[] args){
        // Utilizando switch e dados os valores de 1 a 7 imprima se é dia útil ou final de semana
        // Considerando 1 como domingo

        byte dia = 5;

        switch (dia){
            case 1:
                System.out.println("Final de semana");
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                System.out.println("Dia de semana");
                break;
            case 7:
                System.out.println("Fim da semana");
                break;
            default:
                System.out.println("Opção invalida");
                break;
        }
    }
}
