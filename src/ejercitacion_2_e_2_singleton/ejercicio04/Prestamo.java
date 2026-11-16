package ejercitacion_2_e_2_singleton.ejercicio04;

import java.time.LocalDate;

public class Prestamo {
    private final String idEjemplar;
    private final String socio;
    private final LocalDate fecha;

    public Prestamo(String idEjemplar, String socio, LocalDate fecha) {
        this.idEjemplar = idEjemplar;
        this.socio = socio;
        this.fecha = fecha;
    }

    public String getIdEjemplar() {
        return idEjemplar;
    }

    public String getSocio() {
        return socio;
    }

    @Override
    public String toString() {
        return "Ejemplar: " + idEjemplar + " | Socio: " + socio + " | Fecha: " + fecha;
    }
}