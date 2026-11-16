package ejercitacion_3_e_2_factory_method.ejercicio10;

import java.util.UUID;

public final class TituloPropiedadArgentina implements TituloPropiedad {
    private final String matricula;
    private final String titular;
    private final String selloNotarial;

    public TituloPropiedadArgentina(SolicitudNotarial solicitud) {
        if (!solicitud.getIdentificadorCatastral().startsWith("MAT-")) {
            throw new SecurityException("Formato de matrícula argentina inválido (debe iniciar con MAT-).");
        }
        this.matricula = solicitud.getIdentificadorCatastral();
        this.titular = solicitud.getTitular();
        this.selloNotarial = "RPI-AR-" + UUID.randomUUID().toString().substring(0, 10).toUpperCase();
    }

    @Override
    public String obtenerCodigoValidacionNotarial() {
        return selloNotarial;
    }

    @Override
    public String generarDocumentoOficial() {
        return String.format("[ESCRITURA PÚBLICA AR] Titular: %s | Matrícula: %s | Sello Digital: %s",
                titular, matricula, selloNotarial);
    }
}