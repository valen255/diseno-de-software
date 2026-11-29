package ejercitacion_4_e_2_observer.ejercicio10;

public class AnalisisLegalCorporativo implements CumplimientoObserver {
    @Override
    public String getNombreEntidad() { return "Departamento Análisis Legal"; }

    @Override
    public void auditarCambioRiesgo(String cuentaCorporativa, String nuevoNivel) {
        System.out.println("  [Legal] Revisando cláusulas contractuales y jurisdicción para riesgo: " + nuevoNivel);
    }
}