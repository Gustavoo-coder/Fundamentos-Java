package learn.java.introducao;

public class Aula04Aritimeticos {
    public static void main (String[] args){
        // operadores aritimeticos: São sinais para fazer realização de soma
        // operadores basico: soma, subtração, multiplicação e divisão.

        // soma
        int numero1 = 5;
        int numero2 = 5;
        int totalSoma = numero1 + numero2;
        System.out.println("Resultado da soma: " + totalSoma);


        // subtração
        int numero3 = 4;
        int numero4 = 5;
        int resutaldoSubtracao = numero3 - numero4;
        System.out.println("Resutaldo subtração: " + resutaldoSubtracao);


        // divisão
        int numero5 = 4;
        int numero6 = 2;
        int resultadoDivisao = numero5 / numero6;
        System.out.println("Resultado da divisão: " + resultadoDivisao);

        // Multiplicação
        int numero7 = 8;
        int numero8 = 8;
        int resultadoMultiplicacao = numero7 * numero8;
        System.out.println("Resultado da multiplicação: " + resultadoMultiplicacao);



        // % - descobre o resto da divisão
        int resto  = 5 % 3;
        System.out.println("resto da divisão: " + resto);

        // relacionais: são operadores que comparam

        /*Tipos de operadores:
            > - Maior que
            < - Menor que
            >=  - Maior ou igual a
            <= - Menor ou igual a
            == - Igua á
            != - Diferente de
        * */

        boolean isDoisMaiorQueDois = 2 != 1;
        System.out.println("resultado: " + isDoisMaiorQueDois);


        // operadores logicos: AND, OR e NOT
        // AND: &&
        // OR: ||
        // NOT: !


        //Treinando com operador OR
        double CustoViagem = 50000;
        double TotalEconomia = 80000;
        boolean resposta = CustoViagem >= TotalEconomia || TotalEconomia > CustoViagem;

        System.out.println(resposta);


        System.out.println("Operadores - Atribuição");

        int contador = 1;
        contador +=10;
        System.out.println("Saida: " + contador);

        // pre e pos incremento
        System.out.println("pre e pos incremento");

        int numero = 10;
        // pos- incremento
        System.out.println("Pós incremento");
        numero++;
        System.out.println("Pré incremento");
        // pré incremento
        ++numero;
        System.out.println(numero);
    }

}
