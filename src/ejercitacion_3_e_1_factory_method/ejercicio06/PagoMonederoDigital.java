package ejercitacion_3_e_1_factory_method.ejercicio06;

public class PagoMonederoDigital implements PasarelaPago {
    @Override
    public String procesarTransaccion(double montoBase) {
        return String.format("COMPROBANTE-WALLET | Sin comisiones | Total cobrado: $%.2f", montoBase);
    }
}