package ejercitacion_3_e_2_factory_method.ejercicio09;

public class SensorModBus implements SensorHardware {
    @Override
    public void configurarBus(int direccionMemoria, int frecuenciaHz) {
        if (direccionMemoria < 1 || direccionMemoria > 247) {
            throw new IllegalArgumentException("Dirección esclavo ModBus fuera de rango (1-247).");
        }
        System.out.printf("[ModBus RTU] Esclavo 0x%02X inicializado a %d baud.%n", direccionMemoria, frecuenciaHz);
    }

    @Override
    public double leerValor() {
        return 23.8;
    }

    @Override
    public String getBusProtocolo() {
        return "MODBUS";
    }
}