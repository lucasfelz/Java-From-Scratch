import java.util.Scanner;

public class CalcularPositivosEncerrarNegativos {
    static void main(String[] args) {
        /*
        * 7. Criar um programa que enquanto estiver recebendo números positivos,
        * imprime no console a soma dos números inseridos, caso receba um número negativo,
        * encerre o programa. Tente utilizar a estrutura do while.
         */

        Scanner sc = new Scanner(System.in);

        int soma = 0;
        int numero = 0;

        while (numero >= 0) {

            System.out.println("Digite um número: ");

            String inputUser = sc.nextLine();

            try {
                numero = Integer.parseInt(inputUser);
            } catch(NumberFormatException e) {
                System.out.println("Você não digitou um ano válido. Digite apenas números.");
                continue;
            }

            if (numero >= 0) {
                soma += numero;
                System.out.printf("Soma atual: %d\n", soma);
            }

        }

        System.out.println("Número negativo digitado. Encerrando o programa.");
        sc.close();
    }
}
