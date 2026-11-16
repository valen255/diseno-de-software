package ejercitacion_2_e_2_singleton.ejercicio02;

import java.time.LocalDate;
import java.time.LocalTime;

public class Actividad {
    private final LocalDate fecha;
    private final LocalTime hora;
    private final String sector;
    private final String descripcion;

    public Actividad(String sector, String descripcion) {
        this.fecha = LocalDate.now();
        this.hora = LocalTime.now();
        this.sector = sector;
        this.descripcion = descripcion;
    }

    public String getSector() {
        return sector;
    }

    @Override
    public String toString() {
        return "[" + fecha + " " + hora.withNano(0) + "] (" + sector + ") - " + descripcion;
    }
}
