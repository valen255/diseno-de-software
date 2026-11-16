package ejercitacion_2_e_1_singleton.ejercicio07;

public class TrabajoImpresion {
    private final String nombreArchivo;
    private final String autor;

    public TrabajoImpresion(String nombreArchivo, String autor) {
        this.nombreArchivo = nombreArchivo;
        this.autor = autor;
    }

    @Override
    public String toString() {
        return "'" + nombreArchivo + "' (Autor: " + autor + ")";
    }
}