package ejercitacion_4_e_1_observer.ejercicio10;

public class ReporteRegulatorio implements RiesgoObserver {
    @Override
    public String getNombreSubsistema() { return "Generador de Reportes Regulatorios"; }

    @Override
    public void evaluarRiesgo(String clienteId, String nivelRiesgo) {
        System.out.println("    -> [Reportes] Generando legajo regulatorio para auditoría externa.");
    }
}