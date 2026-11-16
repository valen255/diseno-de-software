package ejercitacion_3_e_1_factory_method.ejercicio03;

public class ServicioEmail extends ServicioNotificacion {
    private final String correo;

    public ServicioEmail(String correo) {
        this.correo = correo;
    }

    @Override
    public Notificador crearNotificador() {
        return new NotificadorEmail(correo);
    }
}