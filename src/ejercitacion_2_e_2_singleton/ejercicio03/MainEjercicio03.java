package ejercitacion_2_e_2_singleton.ejercicio03;

public class MainEjercicio03 {
    public static void main(String[] args) {
        CatalogoLibros pantallaPersonal = CatalogoLibros.getInstance();
        CatalogoLibros pantallaConsulta = CatalogoLibros.getInstance();

        pantallaPersonal.agregarLibro("L001", "Refactoring", "Martin Fowler", 4);
        pantallaPersonal.agregarLibro("L002", "Design Patterns", "Erich Gamma", 2);

        System.out.println("Consulta inmediata desde pantalla de usuario:");
        pantallaConsulta.listarTodos().forEach(System.out::println);

        pantallaPersonal.actualizarEjemplares("L002", 5);
        System.out.println("\nBúsqueda por autor 'Gamma' en pantalla consulta:");
        pantallaConsulta.buscarPorTituloOAutor("Gamma").forEach(System.out::println);
    }
}