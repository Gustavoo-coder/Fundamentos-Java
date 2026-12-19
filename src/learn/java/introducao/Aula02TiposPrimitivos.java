package learn.java.introducao;

public class Aula02TiposPrimitivos {
    public static void main (String[] args){
        /*
         Tipos primitivos: tipos de valores armazenados na memoria do computador.
         Em java tempos 8 tipos primitivos:
         - int
         - double
         - short
         - char
         - boolean
         - float
         - byte
         - long
         */

        // forma de escrita das variavéis:
        // casting: forma de forçar uma conversão de uma dado para outro no java
        int idadeTavares = (byte) 21; // aplicando casting
        double salarioBruto = (int) 4000;
        float salarioLiquido = 3500.00F;
        byte numero = (char) 2;
        short pavilhao = 63;
        char corredor = 'B';
        boolean preso = true;
        int  quantoTempoPreso =  20;

        System.out.println("Idade: " + idadeTavares + " anos");
        System.out.println("corredor: " + corredor);
        System.out.println("Numero: " + numero);
        System.out.println("Tempo de prisão: " + quantoTempoPreso);
        System.out.println("Pavilhão: " + pavilhao);
        System.out.println("Valor  do auxilio para familia: " +  salarioLiquido);


        // String não é um tipo primitivo mas sim uma referencia
        String nome = "Gustavo";
        System.out.println("Nome: " + nome);

    }

}
