package ejercitacion_3_e_1_factory_method.ejercicio09;

public class FactoriaMQTT extends FactoriaIoT {
    @Override
    public ConectorIoT crearConector() {
        return new ConectorMQTT();
    }
}