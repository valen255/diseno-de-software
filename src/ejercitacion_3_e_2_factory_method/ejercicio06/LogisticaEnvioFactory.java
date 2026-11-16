package ejercitacion_3_e_2_factory_method.ejercicio06;

public abstract class LogisticaEnvioFactory {
    public abstract ServicioTransporte crearTransporte();
    protected abstract void validarDestino(String provincia, double pesoKg);

    public CotizacionEnvio cotizarOrden(String provincia, double pesoKg, double distanciaKm) {
        if (provincia == null || provincia.isBlank()) {
            throw new IllegalArgumentException("La provincia de destino es obligatoria.");
        }
        validarDestino(provincia, pesoKg);
        ServicioTransporte transporte = crearTransporte();
        return transporte.calcularEnvio(pesoKg, distanciaKm);
    }
}