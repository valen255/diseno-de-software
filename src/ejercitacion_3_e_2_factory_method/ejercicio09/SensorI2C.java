package ejercitacion_3_e_2_factory_method.ejercicio09;

public class SensorI2C implements SensorHardware {
    @Override
    public void configurarBus(int direccionMemoria, int frecuenciaHz) {
        if (direccionMemoria < 0x08 || direccionMemoria > 0x77) {
            throw new IllegalArgumentException("Dirección I2C de 7 bits inválida.");
        }
        System.out.printf("[Bus I2C] Dispositivo en 0x%02X configurado a %d Hz.%n", direccionMemoria, frecuenciaHz);
    }

    @Override
    public double leerValor() {
        return 61.2;
    }

    @Override
    public String getBusProtocolo() {
        return "I2C";
    }
}