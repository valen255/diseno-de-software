package ejercitacion_3_e_1_factory_method.ejercicio04;

import java.util.List;

public class ExportadorPDF implements ExportadorReporte {
    @Override
    public void exportar(String encabezado, List<String> filas) {
        System.out.println("=== GENERANDO ARCHIVO PDF ===");
        System.out.println("TÍTULO: " + encabezado);
        for (String fila : filas) {
            System.out.println("  | " + fila + " |");
        }
        System.out.println("=== FIN PDF ===\n");
    }
}