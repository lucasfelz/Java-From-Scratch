package ObjectsEClass;


public class Produto {
    String nome;
    double preco;
    static double desconto = 0.25;



    // alterando construtor padrao

    Produto(String nomeInicial, double preco) {
        nome = nomeInicial;
    }
    /*

    * Se quisessemos manter ainda o construtor padrão, precisariamos definir ele novamente já que
    * ao definir um outro construtor, acabamos sobrescrevendo o construtor padrão
    */
    Produto() {
    }

    /*

    * Podemos ter vários construtores definidos na classe;
    *
    * Produto(string nomeInicial, double precoInicial, double desconoInicial) {
    *   nome = nomeInicial;
    *   preco = precoInicial;
    *   desconto = descontoInicial;
    * }
    *
    * Se colocarmos void na frente do construtor ele deixa de ser um construtor e
    * passa a ser um metodo qualquer.
    * Então a definicao do construtor é ter o mesmo nome da classe sem nenhum tipo de retorno;
    * Tem corpo como qualquer outro metodo e recebe parametros para inicializacao de objetos.
    *
     */


    // metodo preco com desconto
    /*
    * como o objeto ja tem todos os parametros necessarios, eles nao sao passados como variveis/parametros
    * dentro do metodo
    */
    double precoComDesconto() {
        return preco * (1 - desconto);
    }

    double precoComDesconto(double descontoDoGerente) {
        return preco * (1 - (desconto + descontoDoGerente));
    }
}
