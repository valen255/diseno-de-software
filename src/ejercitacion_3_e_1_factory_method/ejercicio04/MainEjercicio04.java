package ejercitacion_3_e_1_factory_method.ejercicio04;

import java.util.List;

public class MainEjercicio04 {
    public static void main(String[] args) {
        List<String> balance = List.of(
                "Ingresos Operativos - $450000",
                "Gastos Administrativos - $120000",
                "Resultado Neto - $330000"
        );

        GeneradorReporteFinanciero genPdf = new GeneradorReportePDF();
        genPdf.generarYExportar("Balance Mensual Noviembre", balance);

        GeneradorReporteFinanciero genCsv = new GeneradorReporteCSV();
        genCsv.generarYExportar("Concepto Monto", balance);
    }
}