import java.util.Scanner;

public class CalcPrimeNumber {

    static boolean ehPrimo(long n) {

        if (n < 2) return false;

        if (n == 2) return true;

        if (n % 2 == 0) return false;

        for (long i = 3; i <= n / i; i += 2) { // equivale a i*i <= n

            if (n % i == 0) return false;

        }

        return true;

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long numero;

        while (true) {

            System.out.print("Digite um número inteiro: ");

            String entrada = sc.nextLine().trim();

            try {

                numero = Long.parseLong(entrada);

                break;

            } catch (NumberFormatException e) {

                System.out.println("Entrada inválida. Digite um número inteiro.");

            }

        }

        if (ehPrimo(numero)) {

            System.out.println(numero + " é primo.");

        } else {

            System.out.println(numero + " não é primo.");

        }

    }

}
