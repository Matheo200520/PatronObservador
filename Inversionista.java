public class Inversionista implements Observador {
    private String nombre;

    public Inversionista(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(String accion, double precio) {
        System.out.println("🔔 Notificación para " + nombre + 
                           ": La acción " + accion + " cambió a $" + precio);
    }
}
