package ejercitacion_4_e_2_observer.ejercicio10;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CuentaCorporativa {
    private String numeroCuenta;
    private String nivelRiesgo;
    private List<CumplimientoObserver> observadores = new CopyOnWriteArrayList<>();

    public CuentaCorporativa(String numeroCuenta, String nivelInicial) {
        this.numeroCuenta = numeroCuenta;
        this.nivelRiesgo = nivelInicial;
    }

    public void registrarEntidadRegulatoria(CumplimientoObserver obs) {
        observadores.add(obs);
    }

    public List<String> alterarPerfilRiesgo(String nuevoNivel) {
        this.nivelRiesgo = nuevoNivel;
        System.out.println("\n[Cuenta Corporativa " + numeroCuenta + "] Alteración de riesgo -> " + nuevoNivel);
        List<String> registroAuditoria = new ArrayList<>();

        for (CumplimientoObserver obs : observadores) {
            try {
                obs.auditarCambioRiesgo(numeroCuenta, nuevoNivel);
                registroAuditoria.add("OK -> " + obs.getNombreEntidad());
            } catch (Exception e) {
                registroAuditoria.add("FALLO -> " + obs.getNombreEntidad() + " (" + e.getMessage() + ")");
            }
        }
        return Collections.unmodifiableList(registroAuditoria);
    }
}