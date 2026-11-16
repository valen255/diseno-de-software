package ejercitacion_2_e_1_singleton.ejercicio10;

import java.time.Instant;

public final class EventoAuditoria {
    private final long secuencia;
    private final Instant marcaTemporal;
    private final String idSesion;
    private final String accionCritica;

    public EventoAuditoria(long secuencia, String idSesion, String accionCritica) {
        this.secuencia = secuencia;
        this.marcaTemporal = Instant.now();
        this.idSesion = idSesion;
        this.accionCritica = accionCritica;
    }

    @Override
    public String toString() {
        return String.format("#%04d | %s | Sesión: %s | Acción: %s",
                secuencia, marcaTemporal, idSesion, accionCritica);
    }
}