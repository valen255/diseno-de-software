package ejercitacion_3_e_2_factory_method.ejercicio08;

public class FactoriaJSON extends FactoriaImportador {
    @Override
    public ImportadorDatos crearImportador() {
        return new ImportadorJSON();
    }
}