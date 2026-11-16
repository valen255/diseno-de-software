package ejercitacion_3_e_1_factory_method.ejercicio09;

public class ConectorHTTP implements ConectorIoT {
    @Override
    public void inicializarCanal(String endpoint, String tokenSeguridad) {
        if (!endpoint.startsWith("https://")) {
            throw new IllegalArgumentException("El conector IoT HTTP exige HTTPS obligatorio.");
        }
        System.out.println("[HTTPS REST] Sesión establecida con " + endpoint);
    }

    @Override
    public void enviarTelemetria(String payload) {
        System.out.println("[HTTPS POST] " + payload);
    }

    @Override
    public String getProtocolo() {
        return "HTTPS";
    }
}