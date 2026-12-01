public class Switch1 {
    static void main(String[] args) {
        /*
        Forma menos usual do switch (switch sem break - grande maioria das vezes vai ser usado com break):

        *No exemplo abaixo só é interessante usar o switch case pq desejamos mostrar que quanto mais um
        aluno sobe de faixa, mais coisas ele tem que saber... do nivel atual e dos abaixo.
        Em geral vamos querer usar break entre as opcoes para justamete parar, emulando o comportamento do if,
        else if.
         */

        String faixa = "preta";

        switch (faixa.toLowerCase()) {
            case "preta":
                System.out.println("Sei o Bassai-Dai...");
            case "marrom":
                System.out.println("Sei o Tekki Shodan");
            case "roxa":
                System.out.println("Sei o Heian Godan");
            case "verde":
                System.out.println("Sei o Heian Yodan");
            case "laranja":
                System.out.println("Sei o Heian Sandan");
            case "vermelha":
                System.out.println("Sei o Heian Nidan");
            case "amarela":
                System.out.println("Sei o Heian Shodan");
//            default:
//                System.out.println("Não sei nada");
        }


    }
}
