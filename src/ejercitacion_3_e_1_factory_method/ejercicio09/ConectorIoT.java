package ejercitacion_3_e_1_factory_method.ejercicio09;

public interface ConectorIoT {
    void inicializarCanal(String endpoint, String tokenSeguridad);
    void enviarTelemetria(String payload);
    String getProtocolo();
}