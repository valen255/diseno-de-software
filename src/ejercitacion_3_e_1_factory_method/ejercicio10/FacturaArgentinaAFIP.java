package ejercitacion_3_e_1_factory_method.ejercicio10;

import java.util.UUID;

public final class FacturaArgentinaAFIP implements ComprobanteFiscal {
    private final String cae;
    private final String cuit;
    private final double totalConIva;

    public FacturaArgentinaAFIP(ContextoFiscal ctx) {
        if (!ctx.getIdentificacionTributaria().matches("\\d{11}")) {
            throw new SecurityException("CUIT argentino inválido: debe contener 11 dígitos numéricos.");
        }
        this.cuit = ctx.getIdentificacionTributaria();
        this.totalConIva = ctx.getImporteNeto() * 1.21;
        this.cae = "CAE-" + UUID.randomUUID().toString().substring(0, 12).toUpperCase();
    }

    @Override
    public String generarXMLFirmado() {
        return String.format("<FacturaAR><CUIT>%s</CUIT><Total>%.2f</Total><CAE>%s</CAE></FacturaAR>",
                cuit, totalConIva, cae);
    }

    @Override
    public String obtenerCodigoAutorizacion() {
        return cae;
    }
}