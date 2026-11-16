package ejercitacion_3_e_1_factory_method.ejercicio08;

public class CompresorGZ implements Compresor {
    @Override
    public void comprimir(String rutaArchivo) {
        System.out.println("[GZIP] Comprimiendo flujo '" + rutaArchivo + "' -> " + rutaArchivo + ".gz");
    }
}