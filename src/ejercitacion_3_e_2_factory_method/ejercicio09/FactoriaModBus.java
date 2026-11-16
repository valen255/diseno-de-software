package ejercitacion_3_e_2_factory_method.ejercicio09;

public class FactoriaModBus extends FactoriaSensoresHardware {
    @Override
    public SensorHardware crearSensor() {
        return new SensorModBus();
    }
}