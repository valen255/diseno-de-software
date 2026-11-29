package ejercitacion_4_e_1_observer.ejercicio10;

public class PrevencionLavado implements RiesgoObserver {
    @Override
    public String getNombreSubsistema() { return "Prevención de Lavado de Dinero (PLA)"; }

    @Override
    public void evaluarRiesgo(String clienteId, String nivelRiesgo) {
        System.out.println("    -> [PLA] Analizando transacciones históricas de " + clienteId);
    }
}