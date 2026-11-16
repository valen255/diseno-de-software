package ejercitacion_2_e_2_singleton.ejercicio09;

public class DocumentoImpresion {
    private final String id;
    private final String nombre;
    private final String sector;
    private final int paginas;

    public DocumentoImpresion(String id, String nombre, String sector, int paginas) {
        this.id = id;
        this.nombre = nombre;
        this.sector = sector;
        this.paginas = paginas;
    }

    @Override
    public String toString() {
        return String.format("[%s] '%s' (%s - %d págs)", id, nombre, sector, paginas);
    }
}