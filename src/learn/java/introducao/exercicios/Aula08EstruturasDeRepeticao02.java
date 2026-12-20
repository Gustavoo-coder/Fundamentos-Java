package learn.java.introducao.exercicios;
import java.util.ArrayList;
import java.util.List;

public class Aula08EstruturasDeRepeticao02 {
    public static void main(String[] args) {
        // imprima todos os  pares numeros de 0 até 1000000

                for(int i = 0; i <= 1000000; i++){
                    if(i % 2 == 0){
                        System.out.println(i);
                    }
                }


        // soma dos numeros
                int total = 0;

                for (int i = 1; i <= 100 ; i++) {
                      total += i;
                }
                System.out.printf("A soma total é: " + total);


    // 2. Contagem de números pares e ímpares
    //Crie um programa que percorra os números de 1 até 100 e conte:
    //- Quantos números são pares.
    //- Quantos números são ímpares.


    List<Integer> NumerosPares = new ArrayList<>();
    List<Integer> NumerosImapres = new ArrayList<>();


    for (int i = 1; i <= 100; i++) {
        if (i % 2 == 0){
                NumerosPares.add(i);
            } else {
                NumerosImapres.add(i);
            }
        }

        System.out.println("Quantidade de numeros pares: " + NumerosPares.size());
        System.out.println("Quantidade de numeros Impares: " + NumerosImapres.size());


//
//        3. Tabuada
//        Solicite um número e mostre sua tabuada de 1 até 10.
//
//        Exemplo: usuário informa 7.
        // ainda não uso a classe scanner

        int numero = 7;

        for (int i = 1; i <= 10 ; i++) {
            System.out.println(numero + " x " + i + " = " + numero * i);
        }


        //        4. Número primo
        //        Crie um programa que receba um número inteiro e verifique se ele é primo.
        //
        //        Um número primo é divisível somente por 1 e por ele mesmo.
        //
        //        Exemplos:
        //        - 2 → Primo.
        //                - 7 → Primo.
        //                - 10 → Não é primo.
        //                - 15 → Não é primo.


        int numeroPrimo = 9;
        int totalDivisores = 0;

        // processamento : pego o numero e faço de 1 até ele mesmo
        for (int i = 1; i <= numeroPrimo ; i++) {

            if(numeroPrimo % i == 0){
              totalDivisores++;
          }

            System.out.println("Numero primo: " + numeroPrimo + " / " + i + " = " + numeroPrimo % i);


        }

        if (totalDivisores == 2){
            System.out.println("numero primo");
            System.out.println("Quantidade de divisores: " + totalDivisores);
        } else {
            System.out.println("Não é numero primo, pois a quantidade de divisores é: " + totalDivisores);
        }

    }
}

