package ejercitacion_4_e_2_observer.ejercicio02;

public class IconoBarraHerramientas implements RedObserver {
    @Override
    public void actualizarEstadoRed(String nuevoEstado) {
        String icono = nuevoEstado.equals("Conectado") ? "🟢 [Wi-Fi Full]" :
                nuevoEstado.equals("Intermitente") ? "🟡 [Wi-Fi Débil]" : "🔴 [Sin Red]";
        System.out.println("[Barra Herramientas] Icono actualizado -> " + icono);
    }
}