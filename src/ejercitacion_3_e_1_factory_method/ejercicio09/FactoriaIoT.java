package ejercitacion_3_e_1_factory_method.ejercicio09;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

public abstract class FactoriaIoT {
    private static final Map<String, Supplier<FactoriaIoT>> REGISTRO_FACTORIAS = new ConcurrentHashMap<>();
    private static final Map<String, AtomicInteger> METRICAS_CANALES = new ConcurrentHashMap<>();

    static {
        registrarFactoria("MQTT", FactoriaMQTT::new);
        registrarFactoria("HTTP", FactoriaHTTP::new);
        registrarFactoria("COAP", FactoriaCoAP::new);
    }

    public abstract ConectorIoT crearConector();

    public static void registrarFactoria(String claveProtocolo, Supplier<FactoriaIoT> proveedor) {
        REGISTRO_FACTORIAS.put(claveProtocolo.toUpperCase(), proveedor);
    }

    public static ConectorIoT obtenerCanalOperativo(String protocolo, String endpoint, String token) {
        Supplier<FactoriaIoT> proveedor = REGISTRO_FACTORIAS.get(protocolo.toUpperCase());
        if (proveedor == null) {
            throw new UnsupportedOperationException("Protocolo IoT no soportado: " + protocolo);
        }
        FactoriaIoT factoria = proveedor.get();
        ConectorIoT conector = factoria.crearConector();
        conector.inicializarCanal(endpoint, token);

        METRICAS_CANALES.computeIfAbsent(conector.getProtocolo(), k -> new AtomicInteger(0)).incrementAndGet();
        return conector;
    }

    public static void imprimirMetricasEstado() {
        System.out.println("=== MÉTRICAS DE CANALES IOT INICIALIZADOS ===");
        METRICAS_CANALES.forEach((proto, cant) ->
                System.out.println("Protocolo " + proto + ": " + cant.get() + " canales activos"));
    }
}