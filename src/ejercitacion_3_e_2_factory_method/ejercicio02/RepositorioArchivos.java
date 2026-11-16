package ejercitacion_3_e_2_factory_method.ejercicio02;

public interface RepositorioArchivos {
    void guardar(String nombreArchivo, byte[] contenido);
    byte[] recuperar(String nombreArchivo);
}