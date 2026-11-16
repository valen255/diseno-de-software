package ejercitacion_3_e_2_factory_method.ejercicio04;

public class FacturaEstandarPDF implements GeneradorComprobante {
    @Override
    public void emitir(String cliente, double subtotal) {
        double iva = subtotal * 0.21;
        double total = subtotal + iva;
        System.out.printf("=== FACTURA ESTÁNDAR PDF ===%nCliente: %s%nSubtotal: $%.2f | IVA (21%%): $%.2f | TOTAL: $%.2f%n============================%n%n",
                cliente, subtotal, iva, total);
    }
}