package ejercitacion_2_e_2_singleton.ejercicio04;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class AdministradorPrestamos {
    private static AdministradorPrestamos instancia;
    private final Map<String, Prestamo> prestamosActivos;

    private AdministradorPrestamos() {
        this.prestamosActivos = new HashMap<>();
    }

    public static AdministradorPrestamos getInstance() {
        if (instancia == null) {
            instancia = new AdministradorPrestamos();
        }
        return instancia;
    }

    public boolean registrarPrestamo(String idEjemplar, String socio, LocalDate fecha) {
        if (prestamosActivos.containsKey(idEjemplar)) {
            System.out.println("RECHAZADO: El ejemplar " + idEjemplar + " ya se encuentra prestado.");
            return false;
        }
        prestamosActivos.put(idEjemplar, new Prestamo(idEjemplar, socio, fecha));
        System.out.println("ÉXITO: Ejemplar " + idEjemplar + " prestado a " + socio);
        return true;
    }

    public boolean registrarDevolucion(String idEjemplar) {
        if (!prestamosActivos.containsKey(idEjemplar)) {
            System.out.println("RECHAZADO: El ejemplar " + idEjemplar + " no tiene préstamo activo.");
            return false;
        }
        prestamosActivos.remove(idEjemplar);
        System.out.println("DEVOLUCIÓN OK: Ejemplar " + idEjemplar + " disponible nuevamente.");
        return true;
    }

    public List<Prestamo> consultarPrestamosPorSocio(String socio) {
        return prestamosActivos.values().stream()
                .filter(p -> p.getSocio().equalsIgnoreCase(socio))
                .collect(Collectors.toUnmodifiableList());
    }
}
