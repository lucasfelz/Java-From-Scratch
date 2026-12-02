/* terminar!
import java.util.Scanner;

public class CalcularBissexto {
    static void main(String[] args) {
        */
/*
        Criar um programa que informa se o ano atual é ano bissexto;
         *//*


        while (true) {

        System.out.println("Bem vindo ao verificador de ano bissexto!");
        System.out.println("Digite o ano que deseja verificar: ");

        Scanner sc = new Scanner(System.in);
        String typedYear = sc.nextLine();
        String verificationYear = typedYear;

        if(Integer.parseInt(typedYear) == true) {
            continue;
        } else {
            System.out.println("Você não digitou um ano. Programa encerrado.");
            System.exit(0);
        }

        Integer numericYear = Integer.parseInt(typedYear);


        // fatiamento de string para verificação dos ultimos dois digitos:
        String lastTwoCharacters = verificationYear.length() > 2
                ? verificationYear.substring(verificationYear.length() - 2)
                : verificationYear;

        if (verificationYear == 00 || numericYear % 400 == 0) {
            System.out.printf("%d é um ano Bissexto.", numericYear);
        } else if (verificationYear == 00 || !numericYear % 400 == 0) {
            System.out.println("%d");
        }


        }
    }
}
*/
