package ejercitacion_3_e_2_factory_method.ejercicio10;

public class RegistroEspanaFactory extends RegistroNotarialFactory {
    @Override
    protected TituloPropiedad construirTitulo(SolicitudNotarial solicitud) {
        return new TituloPropiedadEspana(solicitud);
    }

    @Override
    protected String getJurisdiccionAutorizada() {
        return "ES";
    }
}