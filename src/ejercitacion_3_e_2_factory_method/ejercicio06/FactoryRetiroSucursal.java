package ejercitacion_3_e_2_factory_method.ejercicio06;

public class FactoryRetiroSucursal extends LogisticaEnvioFactory {
    @Override
    public ServicioTransporte crearTransporte() {
        return new RetiroEnSucursal();
    }

    @Override
    protected void validarDestino(String provincia, double pesoKg) {
        if (!provincia.equalsIgnoreCase("Mendoza")) {
            throw new IllegalArgumentException("Retiro en sucursal disponible únicamente en Mendoza.");
        }
    }
}