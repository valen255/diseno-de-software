package ejercitacion_3_e_2_factory_method.ejercicio04;

public class MainEjercicio04 {
    public static void main(String[] args) {
        SistemaFacturacion facturadorEmpresa = new FacturacionPDFFactory();
        facturadorEmpresa.procesarComprobante("TechSolutions S.A.", 50000.0);

        SistemaFacturacion facturadorMostrador = new FacturacionTicketFactory();
        facturadorMostrador.procesarComprobante("Consumidor Final", 3500.0);
    }
}