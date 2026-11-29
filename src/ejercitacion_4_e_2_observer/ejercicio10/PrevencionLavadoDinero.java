package ejercitacion_4_e_2_observer.ejercicio10;

public class PrevencionLavadoDinero implements CumplimientoObserver {
    @Override
    public String getNombreEntidad() { return "Unidad PLA (Prevención Lavado)"; }

    @Override
    public void auditarCambioRiesgo(String cuentaCorporativa, String nuevoNivel) {
        System.out.println("  [PLA] Escaneando transferencias internacionales de cuenta " + cuentaCorporativa);
    }
}