public class Ejecutar {
    public static void main(String[] args) {
        BolsaDeValores bolsa = new BolsaDeValores();

        Inversionista MLC = new Inversionista("Matheo");
        Inversionista CQC = new Inversionista("Cristian");
        Inversionista YPC = new Inversionista("Yover");
        CorredorDeBolsa JQL = new CorredorDeBolsa("Jorge");

        bolsa.registrarObservador(MLC);
        bolsa.registrarObservador(CQC);
        bolsa.registrarObservador(YPC);
        bolsa.registrarObservador(JQL);

        bolsa.setPrecio("Apple", 150.50);
        bolsa.setPrecio("Google", 1320.75);
        bolsa.eliminarObservador(CQC);
        bolsa.setPrecio("Tesla", 720.30);
    }
}
