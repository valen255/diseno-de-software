package ejercitacion_4_e_1_observer.ejercicio02;

public class VentanaMiniatura implements ReproductorObserver {
    @Override
    public void actualizarEstado(String estado, String cancionActual) {
        System.out.println("[Ventana Miniatura] 🪟 -> " + cancionActual + " (" + estado + ")");
    }
}