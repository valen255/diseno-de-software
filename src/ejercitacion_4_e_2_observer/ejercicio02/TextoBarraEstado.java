package ejercitacion_4_e_2_observer.ejercicio02;

public class TextoBarraEstado implements RedObserver {
    @Override
    public void actualizarEstadoRed(String nuevoEstado) {
        System.out.println("[Barra de Estado] Mensaje inferior: Estado de red actual -> " + nuevoEstado);
    }
}