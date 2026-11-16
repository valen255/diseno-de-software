package ejercitacion_3_e_1_factory_method.ejercicio06;

public class FactoryTarjetaCredito extends ProcesadorPagoFactory {
    @Override
    public PasarelaPago crearPasarela() {
        return new PagoTarjetaCredito();
    }

    @Override
    protected double getMontoMinimo() {
        return 1000.0;
    }
}