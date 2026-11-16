package ejercitacion_2_e_2_singleton.ejercicio05;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class GestorSalaLectura {
    private static volatile GestorSalaLectura instancia;
    private static final int CAPACIDAD_MAXIMA = 10;
    private final Set<String> sociosReservados;

    private GestorSalaLectura() {
        this.sociosReservados = new HashSet<>();
    }

    public static GestorSalaLectura getInstance() {
        if (instancia == null) {
            synchronized (GestorSalaLectura.class) {
                if (instancia == null) {
                    instancia = new GestorSalaLectura();
                }
            }
        }
        return instancia;
    }

    public synchronized boolean reservarLugar(String idSocio) {
        if (sociosReservados.contains(idSocio)) {
            return false;
        }
        if (sociosReservados.size() >= CAPACIDAD_MAXIMA) {
            return false;
        }
        sociosReservados.add(idSocio);
        return true;
    }

    public synchronized boolean cancelarReserva(String idSocio) {
        return sociosReservados.remove(idSocio);
    }

    public synchronized int getLugaresDisponibles() {
        return CAPACIDAD_MAXIMA - sociosReservados.size();
    }

    public synchronized Set<String> getReservasActivas() {
        return Collections.unmodifiableSet(new HashSet<>(sociosReservados));
    }
}