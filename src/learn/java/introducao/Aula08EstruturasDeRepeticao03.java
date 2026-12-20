package learn.java.introducao;

public class Aula08EstruturasDeRepeticao03 {
    public static void main(String[] args) {
//        Usando break
//        for (int i = 0; i < 50; i++) {
//            if (i > 25) {
//                break;
//            }
//            System.out.println(i);


            // exercicio

//             entrada: valor do carro
            double ValorCarro = 30000;


            // processamento;
            for (int parcela = 1; parcela <= ValorCarro; parcela++) {
                double valorParcela = ValorCarro / parcela ;

                if (valorParcela >= 1000){
                    System.out.println("Parcela: " + parcela + " R$ " + valorParcela);
                } else {
                    break;
                }
            }



        // radar
        int VelocidadeCarro = 30;

        for (int velocidade = VelocidadeCarro; velocidade <= 120; velocidade+=5) {

            if(velocidade > 110){
                System.out.println("Multa por excesso de velocidade");
                break;
            }
            System.out.println("Velocidade do carro: " + velocidade);

        }


        // Caixa eletronico

        double saldoInicial = 1500;

        while (true){
            if(saldoInicial - 200 < 400){
                System.out.println("Saldo insuficiente");
                break;
            } else {
                saldoInicial -= 200;
            }
            System.out.println("Saldo da conta: " + saldoInicial);

        }



        // upload de arquivos
        int capacidadeMaxima = 500;
        int tamanhoArquivos = 85;
        int quantidadeArquivos = 0;
        int espacoOcupado = 0;

        //Regra: O envio dos arquivos não pode ultrapassar dos 500 mb

        for (int arquivo = 1; ; arquivo++) {
            if (espacoOcupado + tamanhoArquivos > capacidadeMaxima){
                break;
            } else {
                espacoOcupado += tamanhoArquivos;
                quantidadeArquivos++;
            }
        }
        System.out.println("Quantidade de arquivos: " + quantidadeArquivos);
        System.out.println("Espaço ocupado: " + espacoOcupado);

    }
    }

