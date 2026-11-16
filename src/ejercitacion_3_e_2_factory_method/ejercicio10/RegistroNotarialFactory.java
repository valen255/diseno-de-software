package ejercitacion_3_e_2_factory_method.ejercicio10;

import java.util.Objects;

public abstract class RegistroNotarialFactory {
    protected abstract TituloPropiedad construirTitulo(SolicitudNotarial solicitud);
    protected abstract String getJurisdiccionAutorizada();

    public final TituloPropiedad emitirTituloLegal(SolicitudNotarial solicitud) {
        Objects.requireNonNull(solicitud, "La solicitud notarial no puede ser nula.");
        if (!solicitud.getJurisdiccion().equals(getJurisdiccionAutorizada())) {
            throw new SecurityException("Jurisdicción no autorizada para esta factoría: " + solicitud.getJurisdiccion());
        }
        return construirTitulo(solicitud);
    }
}