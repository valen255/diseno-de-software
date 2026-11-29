package ejercitacion_4_e_1_observer.ejercicio02;

public class BarraInferior implements ReproductorObserver {
    @Override
    public void actualizarEstado(String estado, String cancionActual) {
        System.out.println("[Barra Inferior] Estado: " + estado + " | Canción: " + cancionActual);
    }
}