package ejercitacion_3_e_1_factory_method.ejercicio03;

public class MainEjercicio03 {
    public static void main(String[] args) {
        ServicioNotificacion alertaCorreo = new ServicioEmail("valentina@sistema.edu.ar");
        alertaCorreo.notificarAlerta("Su entrega fue registrada con éxito.");

        ServicioNotificacion alertaMovil = new ServicioSMS("+5492615551234");
        alertaMovil.notificarAlerta("Código de verificación: 849201");
    }
}