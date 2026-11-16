package ejercitacion_3_e_1_factory_method.ejercicio06;

public abstract class ProcesadorPagoFactory {
    public abstract PasarelaPago crearPasarela();
    protected abstract double getMontoMinimo();

    public String ejecutarCobro(double monto) {
        if (monto < getMontoMinimo()) {
            throw new IllegalArgumentException(
                    String.format("Monto $%.2f inferior al mínimo permitido ($%.2f) para este medio.",
                            monto, getMontoMinimo()));
        }
        PasarelaPago pasarela = crearPasarela();
        return pasarela.procesarTransaccion(monto);
    }
}