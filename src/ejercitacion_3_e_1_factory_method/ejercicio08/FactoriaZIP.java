package ejercitacion_3_e_1_factory_method.ejercicio08;

public class FactoriaZIP extends FactoriaCompresor {
    @Override
    public Compresor crearCompresor() {
        return new CompresorZIP();
    }
}