package ejercitacion_3_e_1_factory_method.ejercicio09;

public class FactoriaCoAP extends FactoriaIoT {
    @Override
    public ConectorIoT crearConector() {
        return new ConectorCoAP();
    }
}