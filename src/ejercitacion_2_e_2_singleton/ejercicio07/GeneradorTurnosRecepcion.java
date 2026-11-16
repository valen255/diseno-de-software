package ejercitacion_2_e_2_singleton.ejercicio07;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GeneradorTurnosRecepcion {
    private static GeneradorTurnosRecepcion instancia;
    private int contadorActual;
    private final List<TicketAtencion> historial;

    private GeneradorTurnosRecepcion() {
        this.contadorActual = 0;
        this.historial = new ArrayList<>();
    }

    public static GeneradorTurnosRecepcion getInstance() {
        if (instancia == null) {
            instancia = new GeneradorTurnosRecepcion();
        }
        return instancia;
    }

    public TicketAtencion generarSiguienteNumero(String nombreTerminal) {
        contadorActual++;
        TicketAtencion ticket = new TicketAtencion(contadorActual, nombreTerminal);
        historial.add(ticket);
        return ticket;
    }

    public int consultarUltimoNumero() {
        return contadorActual;
    }

    public List<TicketAtencion> obtenerHistorial() {
        return Collections.unmodifiableList(historial);
    }
}