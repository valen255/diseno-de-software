package ejercitacion_3_e_1_factory_method.ejercicio03;

public class ServicioSMS extends ServicioNotificacion {
    private final String numero;

    public ServicioSMS(String numero) {
        this.numero = numero;
    }

    @Override
    public Notificador crearNotificador() {
        return new NotificadorSMS(numero);
    }
}