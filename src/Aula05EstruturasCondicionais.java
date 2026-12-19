public class Aula05EstruturasCondicionais {
    public static void main(String[] args) {
        int idade = 16;
        boolean isAutorizadoComprarBebida = idade >= 18;
        // !

        //
        if(isAutorizadoComprarBebida){
            System.out.println("Maior de idade, pode comprar bebida");
        }
        else {
            System.out.println("Compra negada!");
        }


        // categorias
        int idadeAtleta = 14;

        if(idadeAtleta < 15){
            System.out.println("Categoria Infantil");
        } else if (idadeAtleta <= 18){
            System.out.println("Categoria Juvenil");
        }
        else {
            System.out.println("Categoria Adulto");
        }
    }

}
