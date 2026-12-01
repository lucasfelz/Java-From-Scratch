public class wrapper {
    static void main(String[] args) {
        //byte
        Byte b = 1;
        Short s = 1000;
        Integer i = 1000;
        Long l = 100000L; // precisamos usar L de long pare forçar o uso do Long tipo da variável, uma vez  que se não
        // seria considerado inteiro pelo Java.

        // Exemplo de uso com notação ponto ou modificação via comportamento:
        System.out.println(b.byteValue());
        // Exemplo de conversão de tipos com .parseInt() ou parseDouble() ec
        // podemos usar por exemplo dois métodos seguidos:
        Boolean bo = Boolean.parseBoolean("true");
        System.out.println(bo);
        System.out.println(bo.toString().toUpperCase()); // nao existe to upper case em boolean, mas se
        // converterms antes como string, conseguimos.

    }
}
