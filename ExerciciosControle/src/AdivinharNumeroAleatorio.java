// Online Java - IDE, Code Editor, Compiler

// Online Java is a quick and easy tool that helps you to build, compile, test your programs online.

// Write your Java code here

import java.util.Scanner;

import java.security.SecureRandom;

public class AdivinharNumeroAleatorio {

    public static void main(String[] args) {

        //escolha do uso do secure random por ter mais aleatoriedade

        SecureRandom secureRandom = new SecureRandom();

        int numero = secureRandom.nextInt(101);

        Integer contador = 0;

        Scanner sc = new Scanner(System.in);

        System.out.println("Bem vindo ao jogo da advinhação!");

        System.out.println("Escolheremos um número aleatório " +

                "entre 0 e 100 e você deve tentar advinhar.");

        System.out.println("As regras são: \n1-Vamos escolher um número de 0 a 100. \n" +

                "2 - Você terá 10 chances para advinhar o número. \n" +

                "3 - vamos informar se o número que você escolher é maior ou menor que o número escolhido por nós.");

        System.out.println("Qual número você acha que é?");



        for(contador = 0; contador < 10; contador++) {

            System.out.println("Qual número você acha que foi escolhido?");

            String initialInput = sc.nextLine().trim();

            try {

                Integer inputValidation = Integer.parseInt(initialInput);

            } catch(NumberFormatException e) {

                System.out.println("Valor digitado inválido. Digite um número inteiro.");

                System.out.println("Programa encerrado.");

                System.exit(0);

            }

            Integer escolhido = Integer.parseInt(initialInput);

            if (escolhido < numero) {

                System.out.println("Você escolheu um número menor que o número aleatório.");

            } else if (escolhido > numero) {

                System.out.println("Você escolheu um número maior do que o número aleatório.");

            } else {

                System.out.printf("Você venceu. O número era %d.", numero);

                System.exit(0);

            }

        }

        System.out.printf("Suas chances acabaram... O número era %d", numero);




    }

}

