package ejercitacion_2_e_2_singleton.ejercicio01;



public class MainEjercicio01 {
    public static void main(String[] args) {
        ConfiguracionBiblioteca moduloPrestamos = ConfiguracionBiblioteca.getInstance();
        ConfiguracionBiblioteca moduloConsultas = ConfiguracionBiblioteca.getInstance();

        System.out.println("¿Ambos módulos comparten la misma instancia?: " + (moduloPrestamos == moduloConsultas));

        moduloPrestamos.setNombreBiblioteca("Biblioteca Municipal Santa Rosa");
        moduloPrestamos.setMaxLibrosPorSocio(5);
        moduloPrestamos.setPlazoDevolucionDias(20);

        System.out.println("Nombre en Consultas: " + moduloConsultas.getNombreBiblioteca());
        System.out.println("Máx libros en Consultas: " + moduloConsultas.getMaxLibrosPorSocio());
        System.out.println("Plazo días en Consultas: " + moduloConsultas.getPlazoDevolucionDias());
    }

}
