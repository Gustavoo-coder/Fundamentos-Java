package learn.java.introducao;

public class Aula07EstruturasDeRepeticao {
    public static void main(String[] args) {
    // while, do-while e for;

    // while
        int contador = 10;

        // verifica a condição antes de executar
        while (contador <= 10){
            System.out.println(contador);
            contador++;
        }

        // do-while: executa pela menos uma veze depois verifica a condição
        do{
            System.out.println("Ta no do-while pai " + contador);

        }while (contador <= 2);


        // for:
        for( int i = 0; i < 10; i++ ){
            System.out.println(i);
        }
    }
}
