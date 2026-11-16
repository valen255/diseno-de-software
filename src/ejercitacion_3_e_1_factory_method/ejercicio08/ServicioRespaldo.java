package ejercitacion_3_e_1_factory_method.ejercicio08;

public class ServicioRespaldo {
    private final FactoriaCompresor factoria;

    public ServicioRespaldo(FactoriaCompresor factoria) {
        this.factoria = factoria;
    }

    public void respaldarDirectorio(String archivo) {
        Compresor compresor = factoria.crearCompresor();
        compresor.comprimir(archivo);
    }
}