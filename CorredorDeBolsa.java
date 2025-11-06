public class CorredorDeBolsa implements Observador {
    private String nombre;

    public CorredorDeBolsa(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(String accion, double precio) {
        System.out.println("💼 Corredor " + nombre + " recibió actualización: " + accion + " = $" + precio);
        if (precio < 500) {
            System.out.println("📊 " + nombre + ": Recomienda COMPRAR " + accion + ".");
        } else if (precio > 1000) {
            System.out.println("📉 " + nombre + ": Recomienda VENDER " + accion + ".");
        } else {
            System.out.println("⚖️ " + nombre + ": Mantener posición en " + accion + ".");
        }
    }
}
