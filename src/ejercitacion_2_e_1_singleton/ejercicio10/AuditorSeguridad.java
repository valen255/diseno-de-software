package ejercitacion_2_e_1_singleton.ejercicio10;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public enum AuditorSeguridad {
    INSTANCIA;

    private final List<EventoAuditoria> trazaInmutable = new ArrayList<>();
    private long contadorSecuencia = 0;

    public synchronized void registrarEvento(String idSesion, String accionCritica) {
        if (idSesion == null || idSesion.isBlank() || accionCritica == null || accionCritica.isBlank()) {
            throw new IllegalArgumentException("Sesión y acción son obligatorias para auditoría.");
        }
        contadorSecuencia++;
        trazaInmutable.add(new EventoAuditoria(contadorSecuencia, idSesion, accionCritica));
    }

    public synchronized int obtenerTotalRegistros() {
        return trazaInmutable.size();
    }

    public synchronized List<EventoAuditoria> consultarTrazaCompleta() {
        return Collections.unmodifiableList(new ArrayList<>(trazaInmutable));
    }
}