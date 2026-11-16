package ejercitacion_3_e_1_factory_method.ejercicio06;

public class PagoTarjetaCredito implements PasarelaPago {
    @Override
    public String procesarTransaccion(double montoBase) {
        double totalConRecargo = montoBase * 1.10; // 10% recargo financiero
        return String.format("COMPROBANTE-TC | Base: $%.2f | Recargo 10%% | Total cobrado: $%.2f",
                montoBase, totalConRecargo);
    }
}