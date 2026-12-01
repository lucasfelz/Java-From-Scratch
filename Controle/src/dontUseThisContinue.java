public class dontUseThisContinue {
    static void main(String[] args) {

        /*
        Versao do continue rotulado para evitar usar, mas compreender que existe
         */

        externo: for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(i == 1) {
                    continue externo;
                }
                System.out.printf("[%d %d] ", i, j);
            }
            System.out.println();
        }
        System.out.println("Fim!");

    }
}
