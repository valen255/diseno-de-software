package ejercitacion_2_e_2_singleton.ejercicio10;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class AdministradorTurnos {
    private static volatile AdministradorTurnos instancia;
    private final Map<String, Turno> agenda;

    private AdministradorTurnos() {
        this.agenda = new LinkedHashMap<>();
    }

    public static AdministradorTurnos getInstance() {
        if (instancia == null) {
            synchronized (AdministradorTurnos.class) {
                if (instancia == null) {
                    instancia = new AdministradorTurnos();
                }
            }
        }
        return instancia;
    }

    private String generarClave(String profesional, LocalDate fecha, LocalTime horario) {
        return profesional.toLowerCase() + "|" + fecha + "|" + horario;
    }

    public synchronized void cargarHorarioDisponible(String profesional, LocalDate fecha, LocalTime horario) {
        String clave = generarClave(profesional, fecha, horario);
        agenda.putIfAbsent(clave, new Turno(profesional, fecha, horario));
    }

    public synchronized boolean reservarTurno(String paciente, String profesional, LocalDate fecha, LocalTime horario) {
        String clave = generarClave(profesional, fecha, horario);
        Turno turno = agenda.get(clave);
        if (turno == null || !turno.estaDisponible()) {
            return false;
        }
        turno.asignar(paciente);
        return true;
    }

    public synchronized boolean cancelarTurno(String profesional, LocalDate fecha, LocalTime horario) {
        String clave = generarClave(profesional, fecha, horario);
        Turno turno = agenda.get(clave);
        if (turno == null || turno.estaDisponible()) {
            return false;
        }
        turno.liberar();
        return true;
    }

    public synchronized List<String> consultarAgenda() {
        List<String> estado = new ArrayList<>();
        for (Turno t : agenda.values()) {
            estado.add(t.toString());
        }
        return Collections.unmodifiableList(estado);
    }
}