package ejercitacion_4_e_1_observer.ejercicio10;

public class CumplimientoLegal implements RiesgoObserver {
    @Override
    public String getNombreSubsistema() { return "Cumplimiento Legal"; }

    @Override
    public void evaluarRiesgo(String clienteId, String nivelRiesgo) {
        System.out.println("    -> [Legal] Verificando normativas para cliente " + clienteId + " (Riesgo: " + nivelRiesgo + ")");
    }
}