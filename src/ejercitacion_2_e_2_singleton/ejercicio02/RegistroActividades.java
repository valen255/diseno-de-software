package ejercitacion_2_e_2_singleton.ejercicio02;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class RegistroActividades {
    private static RegistroActividades instancia;
    private final List<Actividad> historial;

    private RegistroActividades() {
        this.historial = new ArrayList<>();
    }

    public static RegistroActividades getInstance() {
        if (instancia == null) {
            instancia = new RegistroActividades();
        }
        return instancia;
    }

    public void registrar(String sector, String descripcion) {
        historial.add(new Actividad(sector, descripcion));
    }

    public List<Actividad> obtenerHistorialCompleto() {
        return Collections.unmodifiableList(historial);
    }

    public List<Actividad> filtrarPorSector(String sector) {
        return historial.stream()
                .filter(a -> a.getSector().equalsIgnoreCase(sector))
                .collect(Collectors.toUnmodifiableList());
    }

    public int obtenerTotalEventos() {
        return historial.size();
    }
}