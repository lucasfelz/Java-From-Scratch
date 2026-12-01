import java.util.Scanner;

public class IfElse {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a nota do aluno: ");

        double nota = sc.nextDouble();

        if(nota > 10 || nota < 0) {
            System.out.println("Nota inválida!");
        } else if (nota >= 8.1) {
            System.out.println("Conceito A.");
        } else if (nota >= 7.1) {
            System.out.println("Conceito B.");
        } else {
            if (nota <= 6) {
                System.out.println("Reprovado. Conceito C.");
            }
        }

        sc.close();
    }
}
