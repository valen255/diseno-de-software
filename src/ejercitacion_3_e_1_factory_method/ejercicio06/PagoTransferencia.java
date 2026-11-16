package ejercitacion_3_e_1_factory_method.ejercicio06;

public class PagoTransferencia implements PasarelaPago {
    @Override
    public String procesarTransaccion(double montoBase) {
        double totalConDescuento = montoBase * 0.95; // 5% bonificación
        return String.format("COMPROBANTE-TRF | Base: $%.2f | Desc. 5%% | Total cobrado: $%.2f",
                montoBase, totalConDescuento);
    }
}