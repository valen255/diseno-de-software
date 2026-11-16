package ejercitacion_2_e_1_singleton.ejercicio01;

import java.util.HashMap;
import java.util.Map;

public class AppConfig {
    private static AppConfig instancia;
    private final Map<String, String> propiedades;
    private boolean cargada;

    private AppConfig() {
        this.propiedades = new HashMap<>();
        this.cargada = false;
    }

    public static AppConfig getInstance() {
        if (instancia == null) {
            instancia = new AppConfig();
        }
        return instancia;
    }

    public void cargarConfiguracionInicial(Map<String, String> parametros) {
        if (cargada) {
            System.out.println("AVISO: La configuración maestra ya fue cargada al inicio.");
            return;
        }
        this.propiedades.putAll(parametros);
        this.cargada = true;
    }

    public String obtenerParametro(String clave) {
        return propiedades.getOrDefault(clave, "CLAVE_NO_ENCONTRADA");
    }
}
