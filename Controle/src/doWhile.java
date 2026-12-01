import java.util.Scanner;

public class doWhile {
    static void main(String[] args) {

        /*
        Essa é a unica estrutura de controle que a sentença de codigo vem antes da condição.
         */

        Scanner sc = new Scanner(System.in);

/*        do {

        } while(true);*/

        String texto = "";



        do {
            System.out.println("Você precisa falar as palavras mágicas... ");
            System.out.println("Quer sair?");
            texto = sc.nextLine();
        } while(!texto.equalsIgnoreCase("por favor"));

        System.out.println("Obrigado!");

        sc.close();
    }

}
