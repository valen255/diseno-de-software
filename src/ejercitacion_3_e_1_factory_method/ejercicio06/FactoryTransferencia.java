package ejercitacion_3_e_1_factory_method.ejercicio06;

public class FactoryTransferencia extends ProcesadorPagoFactory {
    @Override
    public PasarelaPago crearPasarela() {
        return new PagoTransferencia();
    }

    @Override
    protected double getMontoMinimo() {
        return 5000.0;
    }
}