package ejercitacion_2_e_2_singleton.ejercicio04;

import java.time.LocalDate;

public class MainEjercicio04 {
    public static void main(String[] args) {
        AdministradorPrestamos mostrador1 = AdministradorPrestamos.getInstance();
        AdministradorPrestamos mostrador2 = AdministradorPrestamos.getInstance();

        mostrador1.registrarPrestamo("EJ-101", "Sofía Sosa", LocalDate.now());
        mostrador2.registrarPrestamo("EJ-101", "Franco Minelli", LocalDate.now());

        mostrador2.registrarDevolucion("EJ-999");

        mostrador2.registrarDevolucion("EJ-101");
        mostrador2.registrarPrestamo("EJ-101", "Franco Minelli", LocalDate.now());

        System.out.println("Préstamos activos de Franco: " + mostrador1.consultarPrestamosPorSocio("Franco Minelli"));
    }
}