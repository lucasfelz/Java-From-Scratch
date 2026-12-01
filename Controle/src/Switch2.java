import java.util.Scanner;

public class Switch2 {
    static void main(String[] args) {

        Scanner sc = new Scanner((System.in));

        String conceito = "";
        System.out.println("Informe a nota do aluno: ");
        int nota = sc.nextInt();


        switch (nota) {
            case 10:
                conceito = "A";
                break;
            case 9:
                conceito = "A";
                break;
        }

        /*
        Acima, poderia reescrever o código da seguinte maneira:
        switch (nota) {
            case 10: case 9:
                conceito = "A";
                break;
        }

        ou mesmo:
        switch (nota) {
            case 10:
            case 9:
                conceito = "A";
                break;
        }


        Em java nao tem range para case, temos que descrever explicitamente todos os valores.
         */

        System.out.println("Conceito é " + conceito);
        sc.close();

    }
}
