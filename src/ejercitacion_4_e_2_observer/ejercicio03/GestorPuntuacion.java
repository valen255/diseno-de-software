package ejercitacion_4_e_2_observer.ejercicio03;

import java.util.ArrayList;
import java.util.List;

public class GestorPuntuacion {
    private int puntaje = 0;
    private List<PuntuacionObserver> oyentes = new ArrayList<>();

    public void registrarOyente(PuntuacionObserver obs) { oyentes.add(obs); }
    public void removerOyente(PuntuacionObserver obs) { oyentes.remove(obs); }

    public void sumarPuntos(int puntosGanados) {
        this.puntaje += puntosGanados;
        notificarOyentes();
    }

    private void notificarOyentes() {
        for (PuntuacionObserver obs : oyentes) {
            obs.onPuntuacionCambiada(puntaje);
        }
    }
}