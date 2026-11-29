package ejercitacion_4_e_1_observer.ejercicio09;

public class ServicioFacturacion implements EventListener {
    @Override
    public void onEvent(String payload) {
        System.out.println("[Servicio Facturación] Generando factura fiscal para transacción: " + payload);
    }
}