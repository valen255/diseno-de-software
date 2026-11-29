package ejercitacion_4_e_1_observer.ejercicio10;

import java.util.ArrayList;
import java.util.List;

public class ClienteBancario {
    private String id;
    private String nivelRiesgo;
    private List<RiesgoObserver> observadores = new ArrayList<>();

    public ClienteBancario(String id, String nivelRiesgoInicial) {
        this.id = id;
        this.nivelRiesgo = nivelRiesgoInicial;
    }

    public void agregarObservador(RiesgoObserver obs) { observadores.add(obs); }

    public void actualizarPerfilRiesgo(String nuevoRiesgo) {
        this.nivelRiesgo = nuevoRiesgo;
        System.out.println("\n[Cliente " + id + "] Cambio de perfil de riesgo detectado -> " + nuevoRiesgo);
        notificarAuditados();
    }

    private void notificarAuditados() {
        for (RiesgoObserver obs : observadores) {
            try {
                obs.evaluarRiesgo(id, nivelRiesgo);
                System.out.println("  [Audit] ✓ " + obs.getNombreSubsistema() + " notificado exitosamente.");
            } catch (Exception e) {
                System.err.println("  [Audit] ❌ ERROR en " + obs.getNombreSubsistema() + ": " + e.getMessage());
            }
        }
    }
}