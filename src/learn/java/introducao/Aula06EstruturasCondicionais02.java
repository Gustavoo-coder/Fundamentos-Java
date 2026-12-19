package learn.java.introducao;

public class Aula06EstruturasCondicionais02 {
    public static void main(String[] args) {
        // Switch
        // Imprimia o dia da semana, considerando domingo com 1


            byte dia = 50;

            switch (dia){
                case 1:
                    System.out.println("Domingo");
                    break;

                case 2:
                    System.out.println("Segunda-Feira");
                    break;

                case  3:
                    System.out.println("Terça-Feira");
                    break;

                case 4:
                    System.out.println("Quarta-Feira");
                    break;

                case 5:
                    System.out.println("Quinta-Feira");
                    break;

                case 6:
                    System.out.println("Sexta-feira");
                    break;

                case 7:
                    System.out.println("Sabádo");
                    break;

                default:
                    System.out.println("Valor invalido");
                    break;
            }


        // Exercio - switch:
        // Dados os valores de 1 a 7, imprima se é dia útil ou final de semana
        // Considerando 1 como domingo

        /*
        byte diaSemana = 1;

        switch (diaSemana){
            case 1:
                System.out.println("Final de semana");
                break;
            case 2:
                System.out.println("Dia util");
                break;
            case 3:
                System.out.println("Dia util");
                break;
            case 4:
                System.out.println("Dia util");
                break;
            case 5:
                System.out.println("Dia util");
                break;
            case 6:
                System.out.println("Dia util");
                break;
            case 7:
                System.out.println("Final de semana");
                break;
            default:
                System.out.println("Opção invalida");
                break;
        }
        */

        // switch moderno:

        byte diaSemana = 9;

        switch (diaSemana){
            case 1,7 -> System.out.println("Final de semana");
            case 2,3,4,5,6 -> System.out.println("Dia útil");
            default -> System.out.println("Opção invalida");
        }

    }
}