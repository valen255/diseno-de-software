package ejercitacion_3_e_1_factory_method.ejercicio10;

import java.util.Objects;

public abstract class EmisorFiscalFactory {
    protected abstract ComprobanteFiscal construirComprobante(ContextoFiscal contexto);
    protected abstract String getJurisdiccionSoportada();

    public final ComprobanteFiscal emitirDocumentoLegal(ContextoFiscal contexto) {
        Objects.requireNonNull(contexto, "El contexto fiscal no puede ser nulo.");
        if (!contexto.getPais().equals(getJurisdiccionSoportada())) {
            throw new SecurityException("Jurisdicción incompatible: esperada " + getJurisdiccionSoportada()
                    + ", recibida " + contexto.getPais());
        }
        return construirComprobante(contexto);
    }
}