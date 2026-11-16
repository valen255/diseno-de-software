package ejercitacion_3_e_2_factory_method.ejercicio04;

public class TicketSimplificadoCaja implements GeneradorComprobante {
    @Override
    public void emitir(String cliente, double subtotal) {
        System.out.printf("--- TICKET CAJA ---%nConsumidor: %s | Total Final (IVA inc.): $%.2f%n-------------------%n%n",
                cliente, subtotal);
    }
}