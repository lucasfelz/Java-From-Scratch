public class DesafioForHardLogic {
    static void main(String[] args) {


        String valor = "#";
        for(int i =1; i <= 5; i++) {
            System.out.println(valor);
            valor += "#";
        }

        /*
        Desafio, criar o mesmo resultado acima sem usar valor numério para controlar o laço for
        
        Resposta abaixo:
         */
        for(String v = "#"; !v.equals("#####"); v += "#" ) {
            System.out.println(v);
        }
    }
}
