import java.util.HashMap;
import java.util.Map;

public class BolsaDeValores extends Subject {

  private Map<String, Double> precios = new HashMap<>();


  public void PreciosBase() {
    precios.put("Apple", 750.55);
    precios.put("Google", 1220.30);
    precios.put("Tesla", 2050.10);
     
    System.out.println("Precios Actuales de las acciones");
    precios.forEach((accion, precio) -> 
        System.out.println(accion + " = $" + precio)
    );
  }


    public void setPrecio(String accion, double nuevoPrecio) {
        precios.put(accion, nuevoPrecio);
        System.out.println("📈 Cambio detectado: " + accion + " = $" + nuevoPrecio);
        notificarObservadores(accion, nuevoPrecio);
    }

    public Double getPrecio(String accion) {
        return precios.get(accion);
    }
}
