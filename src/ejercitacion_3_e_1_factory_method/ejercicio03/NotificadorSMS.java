package ejercitacion_3_e_1_factory_method.ejercicio03;

public class NotificadorSMS implements Notificador {
    private final String telefono;

    public NotificadorSMS(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println("[SMS -> " + telefono + "] " + mensaje);
    }
}