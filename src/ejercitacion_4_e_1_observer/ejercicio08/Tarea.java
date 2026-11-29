package ejercitacion_4_e_1_observer.ejercicio08;

import java.util.ArrayList;
import java.util.List;

public class Tarea {
    private String titulo;
    private String estado;
    private List<TareaObserver> oyentes = new ArrayList<>();

    public Tarea(String titulo) {
        this.titulo = titulo;
        this.estado = "PENDIENTE";
    }

    public void agregarOyente(TareaObserver obs) { oyentes.add(obs); }
    public void removerOyente(TareaObserver obs) { oyentes.remove(obs); }

    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        notificar();
    }

    private void notificar() {
        for (TareaObserver obs : oyentes) {
            obs.onTareaActualizada(titulo, estado);
        }
    }
}