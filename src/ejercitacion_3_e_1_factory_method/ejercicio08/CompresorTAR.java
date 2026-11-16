package ejercitacion_3_e_1_factory_method.ejercicio08;

public class CompresorTAR implements Compresor {
    @Override
    public void comprimir(String rutaArchivo) {
        System.out.println("[TAR] Empaquetando '" + rutaArchivo + "' -> " + rutaArchivo + ".tar");
    }
}