import java.util.Scanner;

public class desafioWhile {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int quantidadeNotas = 0;
        int totalNotas = 0;
        int notaDigitada = 0;

        System.out.println("Digite a nota dos alunos a serem somadas para calular a média da turma.");
        System.out.println("Para encerrar o modo de armazenamento e retornar o resultado do cálculo, digite: -1");

        if (notaDigitada > 10) {
            System.out.println("Nota inválida! Digite uma nota entre 0 e 10.");

        } else if (notaDigitada < -1) {
            System.out.println("Nota inválida! Digite uma nota entre 0 e 10");

        }

        while(notaDigitada != -1) {
            System.out.println("Digite a nota do aluno a ser somada no total: ");
            notaDigitada = sc.nextInt();
            quantidadeNotas += 1;
            totalNotas = totalNotas + notaDigitada;
        }
        sc.close();
        System.out.println("\n\tA média dessa turma foi de: " + (totalNotas / quantidadeNotas));






    }
}
