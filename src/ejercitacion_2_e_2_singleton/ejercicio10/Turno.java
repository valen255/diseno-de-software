package ejercitacion_2_e_2_singleton.ejercicio10;

import java.time.LocalDate;
import java.time.LocalTime;

public class Turno {
    private final String profesional;
    private final LocalDate fecha;
    private final LocalTime horario;
    private String pacienteAsignado;

    public Turno(String profesional, LocalDate fecha, LocalTime horario) {
        this.profesional = profesional;
        this.fecha = fecha;
        this.horario = horario;
        this.pacienteAsignado = null;
    }

    public boolean estaDisponible() {
        return pacienteAsignado == null;
    }

    public void asignar(String paciente) {
        this.pacienteAsignado = paciente;
    }

    public void liberar() {
        this.pacienteAsignado = null;
    }

    @Override
    public String toString() {
        String estado = estaDisponible() ? "DISPONIBLE" : "OCUPADO (" + pacienteAsignado + ")";
        return String.format("%s | %s %s -> %s", profesional, fecha, horario, estado);
    }
}