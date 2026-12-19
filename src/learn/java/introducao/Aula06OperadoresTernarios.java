package learn.java.introducao;

public class Aula06OperadoresTernarios {
    public static void main(String[] args) {
        double salarioUm = 6000;
        String mensagemDoar = "Doar 600 conto pro DevDojo";
        String mensagemNaoDoar = "Sem condições, mas logo logo faço a boa!";
//
//    //operador ternario
        String resultado = salarioUm > 600 ? mensagemDoar : mensagemNaoDoar;
//
        System.out.println(resultado);
//
//    // votação
//    int idade = 16;
//
//    String podeVotar = idade >=16 ? "Pode votar" : "Não pode votar";
//
//    System.out.println(podeVotar);

    // Desafio:
    // condicionais:
        // 1° 0 até 34k paga 9,70%
        // 2° 34k entre 68 paga 37,35%
        // 3° acima de 68k paga 49,50%
        // precisa mostrar o valor final que ele vai pagar

    double salario = 10000;
    double taxa;
    double imposto;
    double valorImposto;
    double totalApagar ;

    if(salario > 0 && salario <= 34000){
        // processamento
        taxa = 9.70;
        imposto = taxa / 100;
        valorImposto = salario * imposto;
        totalApagar = salario - valorImposto;

        System.out.println("Salario Bruto: " + salario);
        System.out.println("Taxa: " + taxa);
        System.out.println("Total a pagar: " + valorImposto);
        System.out.println("Valor final: " + totalApagar);
    }else if(salario >= 34000 && salario <= 68000){
        // processamento
        taxa = 37.35;
        imposto = taxa / 100;
        valorImposto = salario * imposto;
        totalApagar = salario - valorImposto;

        System.out.println("Salario Bruto: " + salario);
        System.out.println("Taxa: " + taxa);
        System.out.println("Total a pagar: " + valorImposto);
        System.out.println("Valor final: " + totalApagar);
    }
    else if (salario > 68000) {
        // processamento
        taxa = 49.50;
        imposto = taxa / 100;
        valorImposto = salario * imposto;
        totalApagar = salario - valorImposto;

        System.out.println("Salario Bruto: " + salario);
        System.out.println("Taxa: " + taxa);
        System.out.println("Total a pagar: " + valorImposto);
        System.out.println("Valor final: " + totalApagar);
    }
    }


}
