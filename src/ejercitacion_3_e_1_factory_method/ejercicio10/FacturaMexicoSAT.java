package ejercitacion_3_e_1_factory_method.ejercicio10;

import java.util.UUID;

public final class FacturaMexicoSAT implements ComprobanteFiscal {
    private final String folioFiscal;
    private final String rfc;
    private final double totalConIva;

    public FacturaMexicoSAT(ContextoFiscal ctx) {
        if (ctx.getIdentificacionTributaria().length() < 12) {
            throw new SecurityException("RFC mexicano inválido.");
        }
        this.rfc = ctx.getIdentificacionTributaria();
        this.totalConIva = ctx.getImporteNeto() * 1.16;
        this.folioFiscal = "CFDI-" + UUID.randomUUID().toString().substring(0, 12).toUpperCase();
    }

    @Override
    public String generarXMLFirmado() {
        return String.format("<CFDI_MX><RFC>%s</RFC><Total>%.2f</Total><Folio>%s</Folio></CFDI_MX>",
                rfc, totalConIva, folioFiscal);
    }

    @Override
    public String obtenerCodigoAutorizacion() {
        return folioFiscal;
    }
}