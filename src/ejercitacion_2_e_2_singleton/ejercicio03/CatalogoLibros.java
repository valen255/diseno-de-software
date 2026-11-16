package ejercitacion_2_e_2_singleton.ejercicio03;

import java.util.*;
import java.util.stream.Collectors;

public class CatalogoLibros {
    private static CatalogoLibros instancia;
    private final Map<String, Libro> libros;

    private CatalogoLibros() {
        this.libros = new LinkedHashMap<>();
    }

    public static CatalogoLibros getInstance() {
        if (instancia == null) {
            instancia = new CatalogoLibros();
        }
        return instancia;
    }

    public void agregarLibro(String codigo, String titulo, String autor, int ejemplares) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("Código obligatorio.");
        }
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título obligatorio.");
        }
        if (ejemplares < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
        if (libros.containsKey(codigo)) {
            throw new IllegalArgumentException("El código ya existe: " + codigo);
        }

        libros.put(codigo, new Libro(codigo, titulo, autor, ejemplares));
    }

    public void actualizarEjemplares(String codigo, int nuevaCantidad) {
        if (nuevaCantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
        Libro libro = libros.get(codigo);
        if (libro == null) {
            throw new NoSuchElementException("Libro no encontrado: " + codigo);
        }
        libro.setEjemplares(nuevaCantidad);
    }

    public List<Libro> buscarPorTituloOAutor(String criterio) {
        String q = criterio.toLowerCase();
        return libros.values().stream()
                .filter(l -> l.getTitulo().toLowerCase().contains(q) || l.getAutor().toLowerCase().contains(q))
                .collect(Collectors.toUnmodifiableList());
    }

    public Collection<Libro> listarTodos() {
        return Collections.unmodifiableCollection(libros.values());
    }
}