package ejercitacion_3_e_2_factory_method.ejercicio06;

public class CorreoPostalTradicional implements ServicioTransporte {
    @Override
    public CotizacionEnvio calcularEnvio(double pesoKg, double distanciaKm) {
        double costo = 1500.0 + (pesoKg * 200.0) + (distanciaKm * 2.5);
        return new CotizacionEnvio("Correo Postal Tradicional", costo, 5);
    }
}