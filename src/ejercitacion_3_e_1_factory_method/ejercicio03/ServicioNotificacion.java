package ejercitacion_3_e_1_factory_method.ejercicio03;

public abstract class ServicioNotificacion {
    public abstract Notificador crearNotificador();

    public void notificarAlerta(String mensaje) {
        Notificador canal = crearNotificador();
        canal.enviar(mensaje);
    }
}