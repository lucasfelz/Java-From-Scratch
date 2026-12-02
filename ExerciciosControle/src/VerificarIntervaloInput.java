package ExerciciosControle;

import java.util.Scanner;

public class VerificarIntervaloInput {
    static void main(String[] args) {
        /*
       Criar um programa que receba um número e verifique se ele está entre 0 e 10 e é par;
         */
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Vamos verificar se o seu número digitado é par ou ímpar.");
            System.out.println("Digite um número entre 0 e 10: ");
            int number = sc.nextInt();


            if (number < 0 || number > 10) {
                System.out.println("Você digitou um número inválido!");
                break;
            }
            if (number % 2 == 0) {
                System.out.println("Você digitou um número par.");
            } else {
                System.out.println("Você digitou um número ímpar.");
            }


        }
    }
}
