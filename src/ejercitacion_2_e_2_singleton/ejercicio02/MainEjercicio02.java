package ejercitacion_2_e_2_singleton.ejercicio02;

public class MainEjercicio02 {
    public static void main(String[] args) {
        RegistroActividades regPrestamos = RegistroActividades.getInstance();
        RegistroActividades regDevoluciones = RegistroActividades.getInstance();
        RegistroActividades regSocios = RegistroActividades.getInstance();

        regSocios.registrar("Atención a Socios", "Alta de socio #104 - Valentina");
        regPrestamos.registrar("Préstamos", "Préstamo de 'Clean Code' al socio #104");
        regDevoluciones.registrar("Devoluciones", "Devolución de 'Patrones de Diseño' por socio #88");
        regPrestamos.registrar("Préstamos", "Préstamo de 'Java Efectivo' al socio #92");

        System.out.println("=== HISTORIAL COMPLETO (" + regSocios.obtenerTotalEventos() + " eventos) ===");
        regSocios.obtenerHistorialCompleto().forEach(System.out::println);

        System.out.println("\n=== FILTRADO POR PRÉSTAMOS ===");
        regDevoluciones.filtrarPorSector("Préstamos").forEach(System.out::println);
    }
}