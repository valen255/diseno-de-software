package ejercitacion_3_e_2_factory_method.ejercicio09;

public class FactoriaSPI extends FactoriaSensoresHardware {
    @Override
    public SensorHardware crearSensor() {
        return new SensorSPI();
    }
}