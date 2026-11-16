package ejercitacion_3_e_1_factory_method.ejercicio04;

import java.util.List;

public abstract class GeneradorReporteFinanciero {
    public abstract ExportadorReporte crearExportador();

    // Método plantilla que combina validación previa + creación + exportación
    public void generarYExportar(String encabezado, List<String> datosFinancieros) {
        if (encabezado == null || encabezado.isBlank()) {
            throw new IllegalArgumentException("El reporte debe tener un encabezado válido.");
        }
        if (datosFinancieros == null || datosFinancieros.isEmpty()) {
            throw new IllegalStateException("No existen registros financieros para exportar.");
        }
        ExportadorReporte exportador = crearExportador();
        exportador.exportar(encabezado, datosFinancieros);
    }
}