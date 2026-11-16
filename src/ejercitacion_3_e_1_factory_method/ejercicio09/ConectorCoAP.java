package ejercitacion_3_e_1_factory_method.ejercicio09;

public class ConectorCoAP implements ConectorIoT {
    @Override
    public void inicializarCanal(String endpoint, String tokenSeguridad) {
        System.out.println("[CoAP UDP] Socket DTLS abierto en " + endpoint);
    }

    @Override
    public void enviarTelemetria(String payload) {
        System.out.println("[CoAP Datagram] " + payload);
    }

    @Override
    public String getProtocolo() {
        return "CoAP";
    }
}