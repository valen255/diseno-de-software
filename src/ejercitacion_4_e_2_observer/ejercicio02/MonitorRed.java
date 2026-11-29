package ejercitacion_4_e_2_observer.ejercicio02;

import java.util.ArrayList;
import java.util.List;

public class MonitorRed {
    private String estadoActual = "Desconectado";
    private List<RedObserver> suscriptores = new ArrayList<>();

    public void suscribir(RedObserver obs) { suscriptores.add(obs); }
    public void desuscribir(RedObserver obs) { suscriptores.remove(obs); }

    public void cambiarEstado(String nuevoEstado) {
        this.estadoActual = nuevoEstado;
        notificarCambio();
    }

    private void notificarCambio() {
        for (RedObserver obs : suscriptores) {
            obs.actualizarEstadoRed(estadoActual);
        }
    }
}