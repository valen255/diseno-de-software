package ejercitacion_4_e_2_observer.ejercicio10;

public interface CumplimientoObserver {
    String getNombreEntidad();
    void auditarCambioRiesgo(String cuentaCorporativa, String nuevoNivel);
}