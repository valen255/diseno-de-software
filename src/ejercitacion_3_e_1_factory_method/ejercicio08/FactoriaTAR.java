package ejercitacion_3_e_1_factory_method.ejercicio08;

public class FactoriaTAR extends FactoriaCompresor {
    @Override
    public Compresor crearCompresor() {
        return new CompresorTAR();
    }
}