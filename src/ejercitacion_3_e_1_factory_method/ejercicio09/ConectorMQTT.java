package ejercitacion_3_e_1_factory_method.ejercicio09;

public class ConectorMQTT implements ConectorIoT {
    @Override
    public void inicializarCanal(String endpoint, String tokenSeguridad) {
        if (tokenSeguridad == null || tokenSeguridad.length() < 8) {
            throw new SecurityException("Token MQTT inválido o inseguro.");
        }
        System.out.println("[MQTT Broker] Suscrito a " + endpoint + " con TLS activo.");
    }

    @Override
    public void enviarTelemetria(String payload) {
        System.out.println("[MQTT Publish] " + payload);
    }

    @Override
    public String getProtocolo() {
        return "MQTT";
    }
}