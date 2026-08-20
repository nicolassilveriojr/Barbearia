public class Fluxo {
    public static void main(String[] args) {


        try{
            metodo1();
        }catch (ArithmeticException | NullPointerException ex){
            String mensagem = ex.getMessage();
            System.out.println("Ocorreu uma exceção");
            System.out.println("Mensagem: "+mensagem);

//ex.printStackTrace();
        }
//catch (NullPointerException ex){
// System.out.println("Tentativa de utilizar uma referência nula: "+ex);
//}


        System.out.println("Início do main");

        System.out.println("Final do main");


    }

    private static void metodo1(){
        System.out.println("Início do método1");
        metodo2();
        System.out.println("Final do método1");
    }


    private static void metodo2(){
        System.out.println("Início do método2");

        for (int i = 1; i <= 5; i++){
            System.out.println(i);

            Conta conta = null;
            conta.depositar();

// int resultado = 10/0;




        }

        System.out.println("Final do método2");

    }

}