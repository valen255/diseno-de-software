package ejercitacion_4_e_1_observer.ejercicio09;

public class ServicioEmail implements EventListener {
    @Override
    public void onEvent(String payload) {
        System.out.println("[Servicio Email] Enviando correo de bienvenida a: " + payload);
    }
}