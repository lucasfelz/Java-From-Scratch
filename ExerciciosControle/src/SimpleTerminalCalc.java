package ExerciciosControle;

import java.util.Scanner;

public class SimpleTerminalCalc {
    static void main(String[] args) {

        int resultado = 0;

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro número inteiro: ");
        int num1 = sc.nextInt();

        System.out.println("Digite a operação (exemplo: '+' / '-' / '*' ou '/':");
        String operacao = sc.next();

        System.out.println("Digite o segundo número inteiro: ");
        int num2 = sc.nextInt();

        switch (operacao) {
            case "+":
                resultado = num1 + num2;
                break;
            case "-":
                resultado = num1 - num2;
                break;
            case "*":
                resultado = num1 * num2;
                break;
            case "/":
                resultado = num1 / num2;
                break;
            default:
                System.out.println("Você digitou uma operação inválida.");
                break;

        }

        System.out.printf("O resultado da operação é: %d\n", resultado);
        sc.close();

    }


}
