package Fundamentos;

public class tiposPrimitivos {
    static void main(String[] args) {

        /*
        Em Java temos 8 tipos primitivos (6 de tipos numericos e 2 de tipos
        diferentes - caractere e booleano.

        Os quatro tipos primitivos numericos inteiros são:
        - byte: representa um único byte na memória do computador. (Armazena valores de -128 a 127);
        - short: Representa dois bytes na memória, dobro do byte;
        - int: Representa 4 bytes, dobro do short;
        - log: Representa 8 bytes, dobro do int
        ------> As unicas diferenças entre eles é a capacidade de armazenamento na memória - o tipo padrão
        da linguagem Java é o int.

        Os 2 ipos numéricos que representam números de ponto flutuante com casas decimais são:
        - float: com 4 bytes, representa números com ponto flutuante, casas decimais;
        - double: com 8 bytes, representa estrutura para números com ponto flutuante que na memória
        do computador tem o dobro da capacidade dos números float;

        Os 2 tipos diferentes são:
        - char: caractere entre aspas simples, ex: 'a', '?', ' ' (espaço em branco), '#';
        - boolean: false & true;


        Observação: literais (ou seja, números em si mesmos) usados no código possuem tipos padrão:
        - Mesmo que eu coloque

        double a = 3 (esse três será int)
        double b = 3.2 (esse b será double)

        ou seja, literais inteiros serão int e literais com ponto flutuante serão double, independentemente
        da marcação da variável.


        Observação2: Sempre que for neessário converter um tipo em outro, converter de um menor para
        um tipo maior será sempre fácil, simples, mas converter de um tipo maior para menor pode ocasionar
        problemas por implicar em perda de dados. Quando formos fazer conversão de tipos maiores para meores,
        precisamos ser explícitos com Java para que ele tenha ciência de que estamos cientes dos problemas
        que podem ocorrer. Exemplo, se eu tentar covnerter 10.999999435 para int, haverá perda de informação.
         */


    }
}
