package ejercitacion_3_e_2_factory_method.ejercicio09;

public class SensorSPI implements SensorHardware {
    @Override
    public void configurarBus(int direccionMemoria, int frecuenciaHz) {
        if (frecuenciaHz <= 0) {
            throw new IllegalArgumentException("Reloj SPI debe ser positivo.");
        }
        System.out.printf("[Bus SPI] Chip Select %d activo a %d Hz.%n", direccionMemoria, frecuenciaHz);
    }

    @Override
    public double leerValor() {
        return 1012.5;
    }

    @Override
    public String getBusProtocolo() {
        return "SPI";
    }
}