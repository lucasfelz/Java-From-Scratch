public class potenciacao {
    static void main(String[] args) {

        int a = 3 - 10;
        int b = (int) Math.pow(a, 3); // Sempre para fazer potenciação precisamos chamar esse método.
        // e se for necessário apenas número inteiro, faça cast para int posto que Math.pow retorna double

        System.out.println(b);
    }
}
