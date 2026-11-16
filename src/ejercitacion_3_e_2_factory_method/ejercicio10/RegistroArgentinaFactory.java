package ejercitacion_3_e_2_factory_method.ejercicio10;

public class RegistroArgentinaFactory extends RegistroNotarialFactory {
    @Override
    protected TituloPropiedad construirTitulo(SolicitudNotarial solicitud) {
        return new TituloPropiedadArgentina(solicitud);
    }

    @Override
    protected String getJurisdiccionAutorizada() {
        return "AR";
    }
}