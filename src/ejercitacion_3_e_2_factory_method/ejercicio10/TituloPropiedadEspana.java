package ejercitacion_3_e_2_factory_method.ejercicio10;

import java.util.UUID;

public final class TituloPropiedadEspana implements TituloPropiedad {
    private final String referenciaCatastral;
    private final String titular;
    private final String codigoSeguroVerificacion;

    public TituloPropiedadEspana(SolicitudNotarial solicitud) {
        if (solicitud.getIdentificadorCatastral().length() < 10) {
            throw new SecurityException("Referencia catastral española incompleta.");
        }
        this.referenciaCatastral = solicitud.getIdentificadorCatastral();
        this.titular = solicitud.getTitular();
        this.codigoSeguroVerificacion = "CSV-ES-" + UUID.randomUUID().toString().substring(0, 10).toUpperCase();
    }

    @Override
    public String obtenerCodigoValidacionNotarial() {
        return codigoSeguroVerificacion;
    }

    @Override
    public String generarDocumentoOficial() {
        return String.format("[NOTA SIMPLE REGISTRAL ES] Titular: %s | Ref. Catastral: %s | CSV: %s",
                titular, referenciaCatastral, codigoSeguroVerificacion);
    }
}