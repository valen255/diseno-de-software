package ejercitacion_3_e_2_factory_method.ejercicio06;

public class FactoryEnvioExpreso extends LogisticaEnvioFactory {
    @Override
    public ServicioTransporte crearTransporte() {
        return new EnvioExpresoPrivado();
    }

    @Override
    protected void validarDestino(String provincia, double pesoKg) {
        if (pesoKg > 50.0) {
            throw new IllegalArgumentException("Envío Expreso excede el límite de 50 kg.");
        }
    }
}