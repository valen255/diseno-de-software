package ejercitacion_2_e_2_singleton.ejercicio06;

import java.time.LocalTime;

public class ConfiguracionHospital {
    private static ConfiguracionHospital instancia;
    private static int contadorCreaciones = 0;

    private String nombreHospital;
    private LocalTime horaApertura;
    private LocalTime horaCierre;
    private int duracionTurnoMinutos;

    private ConfiguracionHospital() {
        contadorCreaciones++;
        this.nombreHospital = "Hospital Regional";
        this.horaApertura = LocalTime.of(8, 0);
        this.horaCierre = LocalTime.of(20, 0);
        this.duracionTurnoMinutos = 30;
    }

    public static ConfiguracionHospital getInstance() {
        if (instancia == null) {
            instancia = new ConfiguracionHospital();
        }
        return instancia;
    }

    public static int getContadorCreaciones() {
        return contadorCreaciones;
    }

    public void actualizarHorarios(LocalTime apertura, LocalTime cierre) {
        if (!cierre.isAfter(apertura)) {
            throw new IllegalArgumentException("El horario de cierre debe ser posterior al de apertura.");
        }
        this.horaApertura = apertura;
        this.horaCierre = cierre;
    }

    public void setDuracionTurnoMinutos(int minutos) {
        if (minutos <= 0) {
            throw new IllegalArgumentException("La duración del turno debe ser positiva.");
        }
        this.duracionTurnoMinutos = minutos;
    }

    public void setNombreHospital(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre inválido.");
        }
        this.nombreHospital = nombre;
    }

    public String getResumen() {
        return String.format("%s | Horario: %s a %s | Turnos: %d min",
                nombreHospital, horaApertura, horaCierre, duracionTurnoMinutos);
    }
}