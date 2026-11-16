package ejercitacion_2_e_2_singleton.ejercicio07;

public class TicketAtencion {
    private final int numero;
    private final String terminal;

    public TicketAtencion(int numero, String terminal) {
        this.numero = numero;
        this.terminal = terminal;
    }

    @Override
    public String toString() {
        return "Ticket #" + numero + " (Emitido en " + terminal + ")";
    }
}