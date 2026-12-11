package ObjectsEClass;

public class AreaCirc {
    public double raio;
    /*
    *Nós podemos adicionar final static a um valor que desejamos que se torne uma constante pertencente a classe
    * e nao as instancias. Ou seja, nesse modo, usando somente static, por exemplo, podemos acessar a variável
    * diretamente na classe, sem ter que instanciar a mesma antes. Porém, quando usamos static, se alterarmos o valor
    * alteramos para todos os objetos também.
    *
    * Em geral, quando usamos satatic em uma variavel, acabamos usando tamém o final pq é comum não querermos que
    * varie esse valor. Nem sempre, mas boa parte das vezes.
     */
    static final double PI = 3.1415;

    // Construtor lembrando que criar um construtor indisponibiliza o construtor padrao
    AreaCirc(double raioInicial) {
        raio = raioInicial;
    }

    // método para calcular a area
    double area() {
        return PI * Math.pow(raio, 2);
    }

    /* tamém é possível criar um método estático, ou seja, pertencente não mais a instancia, mas sim a classe.
    * Lembrando que: podemos ter métodos com nomes iguais desde que a assinatura não seja igual (precisa ter
    *parametros diferentes)
    * Nao podemos diferenciar metodos apenas alterando modificadores de acesso ou tipos de retorno.
    *Method Ovrloading (sobrecarga) só é feita quando alteramos assinatua e assinatura se altera apenas quando alteramos
    *quanditdade de parametros, tipos de parametros e ordem dos tipos dos parametros
    */
    static double area(double raio) {
        return PI * Math.pow(raio, 2);
    }
}
