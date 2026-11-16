package ejercitacion_3_e_1_factory_method.ejercicio03;

public class NotificadorEmail implements Notificador {
    private final String destinatario;

    public NotificadorEmail(String destinatario) {
        this.destinatario = destinatario;
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println("[EMAIL -> " + destinatario + "] " + mensaje);
    }
}