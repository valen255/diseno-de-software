package ejercitacion_2_e_1_singleton.ejercicio01;

import java.util.Map;

public class MainEjercicio01 {
    public static void main(String[] args) {
        AppConfig configInicio = AppConfig.getInstance();
        configInicio.cargarConfiguracionInicial(Map.of(
                "app.nombre", "Sistema Gestión Académica",
                "app.version", "1.0.4",
                "db.host", "localhost:3306"
        ));

        // Otro módulo consulta los parámetros
        AppConfig moduloReportes = AppConfig.getInstance();
        System.out.println("Misma instancia: " + (configInicio == moduloReportes));
        System.out.println("Host BD: " + moduloReportes.obtenerParametro("db.host"));
        System.out.println("Versión: " + moduloReportes.obtenerParametro("app.version"));
    }
}