package ejercitacion_3_e_2_factory_method.ejercicio04;

public class FacturacionTicketFactory extends SistemaFacturacion {
    @Override
    public GeneradorComprobante crearGenerador() {
        return new TicketSimplificadoCaja();
    }
}
