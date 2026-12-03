import java.util.Scanner;

public class CalcularBissexto {
    static void main(String[] args) {
       // Criar um programa que informa se o ano atual é ano bissexto;

        while (true) {

        System.out.println("\nDigite um ano para verificarmos se é bissexto: ");
        //System.out.println("Digite o ano que deseja verificar: ");

        Scanner sc = new Scanner(System.in);
        String typedYear = sc.nextLine();

        try {
            Integer verificationYear = Integer.parseInt(typedYear);
        } catch(NumberFormatException e) {
            System.out.println("Você não digitou um ano válido.");
            System.out.println("Estamos encerrando o programa.");
            System.exit(0);
        }


        Integer numericYear = Integer.parseInt(typedYear);


        // fatiamento de string para verificação dos ultimos dois digitos:
        String lastTwoCharacters = typedYear.length() > 2
                ? typedYear.substring(typedYear.length() - 2)
                : typedYear;

        if (typedYear.equals("00") || numericYear % 400 == 0) {
            System.out.printf("%d é um ano Bissexto.", numericYear);
        } else if (typedYear.equals("00") || !(numericYear % 400 == 0)) {
            System.out.printf("%d não é um ano bissexto.", numericYear);
        } else if (numericYear % 4 == 0) {
            System.out.printf("%d é um ano bissexto.", numericYear);
        } else {
            System.out.printf("%d não é um ano bissexto.", numericYear);
        }
        }
    }
}
