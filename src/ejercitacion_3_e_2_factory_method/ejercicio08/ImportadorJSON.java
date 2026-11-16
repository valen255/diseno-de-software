package ejercitacion_3_e_2_factory_method.ejercicio08;

import java.util.List;

public class ImportadorJSON implements ImportadorDatos {
    @Override
    public List<String> importar(String fuente) {
        System.out.println("[JSON Mapper] Deserializando objetos desde: " + fuente);
        return List.of("{\"id\":1}", "{\"id\":2}");
    }
}