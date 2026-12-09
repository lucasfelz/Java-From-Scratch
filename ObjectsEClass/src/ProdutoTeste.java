public class ProdutoTeste {
    static void main(String[] args) {
        Produto p1 = new Produto();
        p1.nome = "Notebook";
        p1.preco = 4365.99;
        p1.desconto = 0.25;

        var p2 = new Produto();
        p2.nome = "Celular";
        p2.preco = 1499.99;
        p2.desconto = 0.29;

        System.out.println(p1.nome);
        System.out.println(p2.nome);

        double precoFinal1 = p1.precoComDesconto(0);
        double precoFinal2 = p2.precoComDesconto(0.1);
        double mediaCarrinho = (precoFinal1 + precoFinal2) / 2;
    }
}
