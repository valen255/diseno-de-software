package ejercitacion_3_e_2_factory_method.ejercicio02;

public class FactoriaAlmacenamientoNube extends FactoriaRepositorio {
    @Override
    public RepositorioArchivos crearRepositorio() {
        return new AlmacenamientoNube("https://storage.miapp.cloud/media");
    }
}