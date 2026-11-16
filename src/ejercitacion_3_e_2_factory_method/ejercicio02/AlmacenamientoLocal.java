package ejercitacion_3_e_2_factory_method.ejercicio02;

public class AlmacenamientoLocal implements RepositorioArchivos {
    private final String directorioBase;

    public AlmacenamientoLocal(String directorioBase) {
        this.directorioBase = directorioBase;
    }

    @Override
    public void guardar(String nombreArchivo, byte[] contenido) {
        System.out.println("[DISCO LOCAL] Guardando '" + nombreArchivo + "' (" + contenido.length + " bytes) en " + directorioBase);
    }

    @Override
    public byte[] recuperar(String nombreArchivo) {
        System.out.println("[DISCO LOCAL] Leyendo '" + nombreArchivo + "' desde " + directorioBase);
        return new byte[0];
    }
}