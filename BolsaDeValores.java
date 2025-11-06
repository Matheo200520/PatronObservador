import java.util.HashMap;
import java.util.Map;

public class BolsaDeValores extends Subject {
    private Map<String, Double> precios = new HashMap<>();

    public void setPrecio(String accion, double nuevoPrecio) {
        precios.put(accion, nuevoPrecio);
        System.out.println("📈 Cambio detectado: " + accion + " = $" + nuevoPrecio);
        notificarObservadores(accion, nuevoPrecio);
    }

    public Double getPrecio(String accion) {
        return precios.get(accion);
    }
}
