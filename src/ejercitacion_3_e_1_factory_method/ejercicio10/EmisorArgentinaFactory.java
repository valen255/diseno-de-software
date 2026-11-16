package ejercitacion_3_e_1_factory_method.ejercicio10;

public class EmisorArgentinaFactory extends EmisorFiscalFactory {
    @Override
    protected ComprobanteFiscal construirComprobante(ContextoFiscal contexto) {
        return new FacturaArgentinaAFIP(contexto);
    }

    @Override
    protected String getJurisdiccionSoportada() {
        return "AR";
    }
}