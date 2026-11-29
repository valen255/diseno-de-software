package ejercitacion_4_e_1_observer.ejercicio10;

public interface RiesgoObserver {
    String getNombreSubsistema();
    void evaluarRiesgo(String clienteId, String nivelRiesgo);
}