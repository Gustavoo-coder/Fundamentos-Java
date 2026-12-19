package learn.java.introducao;
/*
Crie variáveis para os campos descritos abaixo entre <> e imprima a seguinte mensagem:

Eu <nome>, morando no endereço <endereço>, confirmo que recebi o salário de <salario>, na data <data>.
 */

public class Aula03Exercicio {
    public static void main(String[] args) {

        // dados
        String nome = "Gustavo";
        String endereco = "Rua Benevenuto Magalhães Taques";
        double salario = 2500.00;
        String dataRecebimentoSalario = "16/10/2026";

        // saida:
        System.out.println("Eu " + nome + " ," + " morando no endereço " + endereco + " ," +  "confirmo que recebi os salário de " +  salario + " na data " + dataRecebimentoSalario);
    }
}
