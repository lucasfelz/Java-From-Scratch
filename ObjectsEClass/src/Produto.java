public class Produto {
    String nome;
    double preco;
    double desconto;

    // metodo preco com desconto
    /*
    * como o objeto ja tem todos os parametros necessarios, eles nao sao passados como variveis/parametros
    * dentro do metodo
    */
    double precoComDesconto(double descontoDoGerente) {
        return preco * (1 - (desconto + descontoDoGerente));
    }
}
