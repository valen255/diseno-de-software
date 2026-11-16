package ejercitacion_3_e_2_factory_method.ejercicio08;

import java.util.List;

public class ImportadorXML implements ImportadorDatos {
    @Override
    public List<String> importar(String fuente) {
        System.out.println("[XML DOM Parser] Analizando nodos etiquetados desde: " + fuente);
        return List.of("<item>1</item>", "<item>2</item>");
    }
}