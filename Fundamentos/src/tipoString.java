import java.util.Locale;

public class tipoString {
    static void main(String[] args) {
        /*
        Tipo String permite o uso de métodos, algo como fazer com que as strings tenham comporamentos.
        Fazemos isso utilizando notação ponto:
         */
        System.out.println("Olá pessoal".charAt(2)); // imprime na tela via index o caractere posicao 2 a partir de 0

        String s = "Boa tarde";
        System.out.println(s.concat("!!!"));
        System.out.println(s + "!!!");
        System.out.println(s.startsWith("Boa"));
        System.out.println(s.toLowerCase().startsWith("boa"));
        System.out.println();
        System.out.println(s.length());

    }
}
