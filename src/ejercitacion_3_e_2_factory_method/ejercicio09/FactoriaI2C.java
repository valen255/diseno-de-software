package ejercitacion_3_e_2_factory_method.ejercicio09;

public class FactoriaI2C extends FactoriaSensoresHardware {
    @Override
    public SensorHardware crearSensor() {
        return new SensorI2C();
    }
}