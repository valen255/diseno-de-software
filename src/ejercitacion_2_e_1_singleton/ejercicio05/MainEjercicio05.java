 package ejercitacion_2_e_1_singleton.ejercicio05;

public class MainEjercicio05 {
    public static void main(String[] args) {
        ControladorPuertoSerial brazoRobotico = ControladorPuertoSerial.getInstance();
        ControladorPuertoSerial sensorOptico = ControladorPuertoSerial.getInstance();

        System.out.println("Mismo controlador físico: " + (brazoRobotico == sensorOptico));

        if (brazoRobotico.estaDisponible()) {
            brazoRobotico.enviarComando("MOVER_EJE_X_45");
        }
        System.out.println("Estado leído desde módulo sensor: " + sensorOptico.leerEstado());
    }
}
