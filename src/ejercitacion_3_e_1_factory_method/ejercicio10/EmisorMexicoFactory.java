package ejercitacion_3_e_1_factory_method.ejercicio10;

public class EmisorMexicoFactory extends EmisorFiscalFactory {
    @Override
    protected ComprobanteFiscal construirComprobante(ContextoFiscal contexto) {
        return new FacturaMexicoSAT(contexto);
    }

    @Override
    protected String getJurisdiccionSoportada() {
        return "MX";
    }
}