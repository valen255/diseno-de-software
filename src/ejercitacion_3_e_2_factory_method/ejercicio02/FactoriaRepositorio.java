package ejercitacion_3_e_2_factory_method.ejercicio02;

public abstract class FactoriaRepositorio {
    public abstract RepositorioArchivos crearRepositorio();

    public void respaldarMultimedia(String archivo, byte[] datos) {
        RepositorioArchivos repo = crearRepositorio();
        repo.guardar(archivo, datos);
        repo.recuperar(archivo);
    }
}