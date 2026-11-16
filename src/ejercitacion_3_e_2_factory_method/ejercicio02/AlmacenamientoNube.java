package ejercitacion_3_e_2_factory_method.ejercicio02;

public class AlmacenamientoNube implements RepositorioArchivos {
    private final String bucketUrl;

    public AlmacenamientoNube(String bucketUrl) {
        this.bucketUrl = bucketUrl;
    }

    @Override
    public void guardar(String nombreArchivo, byte[] contenido) {
        System.out.println("[CLOUD S3] Subiendo '" + nombreArchivo + "' (" + contenido.length + " bytes) a " + bucketUrl);
    }

    @Override
    public byte[] recuperar(String nombreArchivo) {
        System.out.println("[CLOUD S3] Descargando '" + nombreArchivo + "' desde " + bucketUrl);
        return new byte[0];
    }
}