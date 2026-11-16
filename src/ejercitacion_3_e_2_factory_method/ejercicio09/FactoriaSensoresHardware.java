package ejercitacion_3_e_2_factory_method.ejercicio09;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

public abstract class FactoriaSensoresHardware {
    private static final Map<String, Supplier<FactoriaSensoresHardware>> REGISTRO = new ConcurrentHashMap<>();
    private static final Map<String, AtomicInteger> METRICAS_DISPOSITIVOS = new ConcurrentHashMap<>();

    static {
        registrarProtocolo("MODBUS", FactoriaModBus::new);
        registrarProtocolo("I2C", FactoriaI2C::new);
        registrarProtocolo("SPI", FactoriaSPI::new);
    }

    public abstract SensorHardware crearSensor();

    public static void registrarProtocolo(String nombre, Supplier<FactoriaSensoresHardware> proveedor) {
        REGISTRO.put(nombre.toUpperCase(), proveedor);
    }

    public static SensorHardware inicializarSensor(String protocolo, int direccion, int frecuencia) {
        Supplier<FactoriaSensoresHardware> proveedor = REGISTRO.get(protocolo.toUpperCase());
        if (proveedor == null) {
            throw new UnsupportedOperationException("Protocolo de hardware no registrado: " + protocolo);
        }
        SensorHardware sensor = proveedor.get().crearSensor();
        sensor.configurarBus(direccion, frecuencia);
        METRICAS_DISPOSITIVOS.computeIfAbsent(sensor.getBusProtocolo(), k -> new AtomicInteger(0)).incrementAndGet();
        return sensor;
    }

    public static void mostrarEstadoOperativo() {
        System.out.println("=== SENSORES ACTIVOS POR BUS ===");
        METRICAS_DISPOSITIVOS.forEach((bus, total) ->
                System.out.println(bus + ": " + total.get() + " dispositivo(s) inicializado(s)"));
    }
}