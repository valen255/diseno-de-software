package ejercitacion_4_e_1_observer.ejercicio05;

public class MainEjercicio05 {
    public static void main(String[] args) {
        SensorHumo sensorPlanta3 = new SensorHumo("Planta 3 - Ala Norte");

        sensorPlanta3.registrarReceptor(new CentralAlarmas());
        sensorPlanta3.registrarReceptor(new SistemaRociadores());
        sensorPlanta3.registrarReceptor(new ServicioConserjeria());

        sensorPlanta3.detectarHumo();
    }
}