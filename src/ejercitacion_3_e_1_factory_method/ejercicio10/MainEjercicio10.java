package ejercitacion_3_e_1_factory_method.ejercicio10;

public class MainEjercicio10 {
    public static void main(String[] args) {
        EmisorFiscalFactory emisorAR = new EmisorArgentinaFactory();
        ContextoFiscal ctxAr = new ContextoFiscal("AR", "20304050607", 100000.0);
        ComprobanteFiscal facturaAr = emisorAR.emitirDocumentoLegal(ctxAr);
        System.out.println("Autorización AR: " + facturaAr.obtenerCodigoAutorizacion());
        System.out.println(facturaAr.generarXMLFirmado());

        System.out.println("---");

        EmisorFiscalFactory emisorMX = new EmisorMexicoFactory();
        ContextoFiscal ctxMx = new ContextoFiscal("MX", "ABC010203XYZ", 50000.0);
        ComprobanteFiscal facturaMx = emisorMX.emitirDocumentoLegal(ctxMx);
        System.out.println("Autorización MX: " + facturaMx.obtenerCodigoAutorizacion());
        System.out.println(facturaMx.generarXMLFirmado());
    }
}