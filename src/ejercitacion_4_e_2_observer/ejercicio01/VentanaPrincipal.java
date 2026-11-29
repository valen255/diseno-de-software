package ejercitacion_4_e_2_observer.ejercicio01;

public class VentanaPrincipal implements ClickObserver {
    @Override
    public void onClick(String nombreBoton) {
        System.out.println("[Ventana Principal] Ejecutando acción asociada al botón: " + nombreBoton);
    }
}