package Controle;
public class dontUseThisBreak {
    static void main(String[] args) {
        /*
        Esse exemplo de uso de break deve ser evitado ao máximo devido
        ao fato de não ser muito claro, deixando o codigo dificil de ler.
        Break Rotulado
         */

        // No exemplo abaixo temos dois lacos for, um externo e um interno, e o break quebra o interno:
/*        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++) {
                if(i == 1) {
                    break;
                }
            }


        }*/

        // Podemos no entanto, referenciar com rotulo e apontar para o for externo e parar exatamente ele:
        externo: for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(i == 1) {
                    break externo;
                }
                System.out.printf("[%d %d] ", i, j);
            }
            System.out.println();
        }
        System.out.println("Fim!");

    }
}
