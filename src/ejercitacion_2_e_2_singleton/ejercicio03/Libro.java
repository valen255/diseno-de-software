package ejercitacion_2_e_2_singleton.ejercicio03;

public class Libro {
    private final String codigo;
    private final String titulo;
    private final String autor;
    private int ejemplares;

    public Libro(String codigo, String titulo, String autor, int ejemplares) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.ejemplares = ejemplares;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getEjemplares() {
        return ejemplares;
    }

    public void setEjemplares(int ejemplares) {
        this.ejemplares = ejemplares;
    }

    @Override
    public String toString() {
        return String.format("[%s] '%s' - %s (Disponibles: %d)", codigo, titulo, autor, ejemplares);
    }
}
