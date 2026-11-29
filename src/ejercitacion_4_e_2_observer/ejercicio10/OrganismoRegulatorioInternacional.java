package ejercitacion_4_e_2_observer.ejercicio10;

public class OrganismoRegulatorioInternacional implements CumplimientoObserver {
    @Override
    public String getNombreEntidad() { return "Regulador Financiero Global"; }

    @Override
    public void auditarCambioRiesgo(String cuentaCorporativa, String nuevoNivel) {
        System.out.println("  [Regulador Global] Reporte oficial recibido para cuenta " + cuentaCorporativa);
    }
}