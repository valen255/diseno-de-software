package ejercitacion_3_e_1_factory_method.ejercicio04;

public class GeneradorReportePDF extends GeneradorReporteFinanciero {
    @Override
    public ExportadorReporte crearExportador() {
        return new ExportadorPDF();
    }
}