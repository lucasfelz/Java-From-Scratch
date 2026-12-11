package ObjectsEClass;

public class DataTeste {
    public static void main(String[] args) {
        // instanciacao de classe
        Data data1 = new Data();

        data1.ano = 1976;


        // possivel tambem com inferenci
        var data2 = new Data(31, 12, 2026);


        System.out.printf("\n\tThis product has been purchased in: %d/%d/%d\n", data1.mes, data1.dia, data1.ano);
        System.out.printf("\n\t%d/%d/%d\n", data2.mes, data2.dia, data2.ano);
    }
}
