package ExerciciosControle;

import java.util.Scanner;

public class VerificarNotaAluno {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Double nota;

        while (true) {

            // fazendo input validation recebendo como string primeiro

            System.out.println("Digite a nota do aluno (formato 'x.xx': ");

            System.out.println("Para encerrar, digite: sair");

            String initialInput = sc.nextLine().trim().replace(',', '.');

            if (initialInput.equalsIgnoreCase("sair")) {

                System.out.println("Obrigado por usar nossos serviços. Programa encerrado.");

                System.exit(0);

            }

            try {

                nota = Double.parseDouble(initialInput);

                if (Double.isNaN(nota) || Double.isInfinite(nota)) {

                    System.out.println("Valor Inválido. programa encerrado.");

                    System.exit(0);

                } else if (nota < 0.0 || nota > 10.0) {

                    System.out.println("Valor da nota digitada deve estar entre 0 e 10.");

                    System.out.println("Programa encerrado.");

                    System.exit(0);

                }

            } catch (NumberFormatException e) {

                System.out.println("Formato Inválido, use números. Exemplo: 7.5");

                System.out.println("Programa encerrado.");

                return;

            }

            if (nota >= 7.0) {

                System.out.println("Aluno aprovado.");

            } else if (nota < 7.0 && nota >= 4.0) {

                System.out.println("Aluno em recuperação.");

            } else {

                System.out.println("Aluno reprovado.");

            }

        }

    }

}


