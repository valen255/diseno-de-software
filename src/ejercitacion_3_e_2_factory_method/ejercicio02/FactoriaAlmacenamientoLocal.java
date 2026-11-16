package ejercitacion_3_e_2_factory_method.ejercicio02;

public class FactoriaAlmacenamientoLocal extends FactoriaRepositorio {
    @Override
    public RepositorioArchivos crearRepositorio() {
        return new AlmacenamientoLocal("C:/MultimediaApp/Archivos");
    }
}