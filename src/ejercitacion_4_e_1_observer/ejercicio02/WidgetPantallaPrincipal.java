package ejercitacion_4_e_1_observer.ejercicio02;

public class WidgetPantallaPrincipal implements ReproductorObserver {
    @Override
    public void actualizarEstado(String estado, String cancionActual) {
        System.out.println("[Widget Home] 🎵 Reproduciendo actualmente: " + cancionActual + " [" + estado + "]");
    }
}