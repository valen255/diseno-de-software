package ejercitacion_4_e_2_observer.ejercicio05;

public class MainEjercicio05 {
    public static void main(String[] args) {
        SensorFotoelectrico sensor = new SensorFotoelectrico();
        sensor.vincularActuador(new PersianasMotorizadas());
        sensor.vincularActuador(new LucesInteriores());

        sensor.detectarLuminosidad(950); // Mediodía soleado
        sensor.detectarLuminosidad(200); // Atardecer nublado
    }
}