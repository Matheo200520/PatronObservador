import java.util.ArrayList;
import java.util.List;

public abstract class Subject {
    private List<Observador> observadores = new ArrayList<>();

    public void registrarObservador(Observador o) {
        observadores.add(o);
    }

    public void eliminarObservador(Observador o) {
        observadores.remove(o);
    }

    public void notificarObservadores(String accion, double precio) {
        for (Observador o : observadores) {
            o.actualizar(accion, precio);
        }
    }
}
