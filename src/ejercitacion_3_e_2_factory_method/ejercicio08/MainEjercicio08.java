package ejercitacion_3_e_2_factory_method.ejercicio08;

public class MainEjercicio08 {
    public static void main(String[] args) {
        new ProcesadorIngestaDatos(new FactoriaCSV()).ejecutarCarga("clientes.csv");
        new ProcesadorIngestaDatos(new FactoriaXML()).ejecutarCarga("catalogo.xml");
        new ProcesadorIngestaDatos(new FactoriaJSON()).ejecutarCarga("eventos.json");
    }
}