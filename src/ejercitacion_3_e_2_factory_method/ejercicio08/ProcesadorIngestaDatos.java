package ejercitacion_3_e_2_factory_method.ejercicio08;

import java.util.List;

public class ProcesadorIngestaDatos {
    private final FactoriaImportador factoria;

    public ProcesadorIngestaDatos(FactoriaImportador factoria) {
        this.factoria = factoria;
    }

    public void ejecutarCarga(String rutaArchivo) {
        ImportadorDatos importador = factoria.crearImportador();
        List<String> registros = importador.importar(rutaArchivo);
        System.out.println("Registros procesados: " + registros.size() + " -> " + registros + "\n");
    }
}