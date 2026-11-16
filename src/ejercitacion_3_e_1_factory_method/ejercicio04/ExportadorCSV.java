package ejercitacion_3_e_1_factory_method.ejercicio04;

import java.util.List;

public class ExportadorCSV implements ExportadorReporte {
    @Override
    public void exportar(String encabezado, List<String> filas) {
        System.out.println("=== GENERANDO ARCHIVO CSV ===");
        System.out.println(encabezado.replace(" ", ";"));
        for (String fila : filas) {
            System.out.println(fila.replace(" - ", ";"));
        }
        System.out.println("=== FIN CSV ===\n");
    }
}