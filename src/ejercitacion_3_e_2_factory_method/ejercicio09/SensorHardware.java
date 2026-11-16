package ejercitacion_3_e_2_factory_method.ejercicio09;

public interface SensorHardware {
    void configurarBus(int direccionMemoria, int frecuenciaHz);
    double leerValor();
    String getBusProtocolo();
}