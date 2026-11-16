package ejercitacion_3_e_2_factory_method.ejercicio06;

public class EnvioExpresoPrivado implements ServicioTransporte {
    @Override
    public CotizacionEnvio calcularEnvio(double pesoKg, double distanciaKm) {
        double costo = 3500.0 + (pesoKg * 450.0) + (distanciaKm * 5.0);
        return new CotizacionEnvio("Envío Expreso Privado", costo, 1);
    }
}