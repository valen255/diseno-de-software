package ejercitacion_3_e_1_factory_method.ejercicio08;

public class CompresorZIP implements Compresor {
    @Override
    public void comprimir(String rutaArchivo) {
        System.out.println("[ZIP] Comprimiendo '" + rutaArchivo + "' -> " + rutaArchivo + ".zip");
    }
}