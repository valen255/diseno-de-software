package ejercitacion_2_e_1_singleton.ejercicio08;

public class ProcesadorPedidos {
    private final ServicioPago servicioPago;

    // Inyección por constructor: permite pasar el Singleton en producción o un Mock en tests
    public ProcesadorPedidos(ServicioPago servicioPago) {
        this.servicioPago = servicioPago;
    }

    public void confirmarCompra(String cuentaCliente, double total) {
        if (servicioPago.procesarPago(cuentaCliente, total)) {
            System.out.println("Pedido confirmado exitosamente.");
        } else {
            System.out.println("Error al procesar el pago del pedido.");
        }
    }
}