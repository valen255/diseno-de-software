package ejercitacion_3_e_2_factory_method.ejercicio06;

public class FactoryCorreoTradicional extends LogisticaEnvioFactory {
    @Override
    public ServicioTransporte crearTransporte() {
        return new CorreoPostalTradicional();
    }

    @Override
    protected void validarDestino(String provincia, double pesoKg) {
        if (pesoKg > 30.0) {
            throw new IllegalArgumentException("Correo Postal no admite paquetes mayores a 30 kg.");
        }
    }
}