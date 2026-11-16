package ejercitacion_3_e_2_factory_method.ejercicio06;

public class CotizacionEnvio {
    private final String servicio;
    private final double costoTotal;
    private final int diasEstimados;

    public CotizacionEnvio(String servicio, double costoTotal, int diasEstimados) {
        this.servicio = servicio;
        this.costoTotal = costoTotal;
        this.diasEstimados = diasEstimados;
    }

    @Override
    public String toString() {
        return String.format("[%s] Costo total: $%.2f | Entrega estimada: %d día(s)",
                servicio, costoTotal, diasEstimados);
    }
}