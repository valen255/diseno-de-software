package ejercitacion_2_e_1_singleton.ejercicio08;

public class PasarelaPagoUnica implements ServicioPago {
    private static volatile PasarelaPagoUnica instancia;

    private PasarelaPagoUnica() {}

    public static PasarelaPagoUnica getInstance() {
        if (instancia == null) {
            synchronized (PasarelaPagoUnica.class) {
                if (instancia == null) {
                    instancia = new PasarelaPagoUnica();
                }
            }
        }
        return instancia;
    }

    @Override
    public boolean procesarPago(String cuenta, double monto) {
        System.out.printf("[PASARELA ÚNICA] Procesando $%.2f para la cuenta %s%n", monto, cuenta);
        return monto > 0;
    }
}