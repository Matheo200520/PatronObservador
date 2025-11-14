public class Ejecutar {
    public static void main(String[] args) {
        BolsaDeValores bolsa = new BolsaDeValores();

        Observador MLC = new Inversionista("Matheo");
        Observador CQC = new Inversionista("Cristian");
        Observador YPC = new Inversionista("Yover");
        Observador JQL = new CorredorDeBolsa("Jorge");
        Observador SQL = new CorredorDeBolsa("Santiago");
        
        bolsa.PreciosBase();


        bolsa.registrarObservador(MLC);
        bolsa.registrarObservador(CQC);
        bolsa.registrarObservador(YPC);
        bolsa.registrarObservador(JQL);
        bolsa.registrarObservador(SQL);

        bolsa.setPrecio("Apple", 150.50);
        bolsa.eliminarObservador(CQC);
        bolsa.setPrecio("Google", 1320.75);
        bolsa.eliminarObservador(SQL);
        bolsa.setPrecio("Tesla", 720.30);
    }
}
