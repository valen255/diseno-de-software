package ejercitacion_3_e_1_factory_method.ejercicio06;

public class FactoryMonederoDigital extends ProcesadorPagoFactory {
    @Override
    public PasarelaPago crearPasarela() {
        return new PagoMonederoDigital();
    }

    @Override
    protected double getMontoMinimo() {
        return 100.0;
    }
}