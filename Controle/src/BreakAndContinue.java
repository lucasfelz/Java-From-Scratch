public class BreakAndContinue {

    static void main(String[] args) {

        /*
        Conceito simples de saída de laço, principalmente
        while e for, uma vez que no if / else não é uma boa opcao.
         */

/*        for (int i = 0; i < 10; i++) {

            if(i == 5) {
                break;
            }

            System.out.println(i);
        }

        System.out.println("Fim!");*/

        /*
        Continue:
         */

        for (int i =0; i < 10; i++) {
            if(i % 2 == 1) {
                continue;
            }
            System.out.println(i);
        }

    }
}
