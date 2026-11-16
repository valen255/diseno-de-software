package ejercitacion_3_e_2_factory_method.ejercicio08;

import java.util.List;

public class ImportadorCSV implements ImportadorDatos {
    @Override
    public List<String> importar(String fuente) {
        System.out.println("[CSV Parser] Leyendo filas delimitadas por punto y coma desde: " + fuente);
        return List.of("RegistroCSV_1", "RegistroCSV_2");
    }
}