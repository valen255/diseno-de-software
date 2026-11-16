package ejercitacion_3_e_2_factory_method.ejercicio06;

public class RetiroEnSucursal implements ServicioTransporte {
    @Override
    public CotizacionEnvio calcularEnvio(double pesoKg, double distanciaKm) {
        return new CotizacionEnvio("Retiro en Sucursal", 0.0, 0);
    }
}