package ejercitacion_4_e_1_observer.ejercicio02;

import java.util.ArrayList;
import java.util.List;

public class MotorReproduccion {
    private List<ReproductorObserver> observadores = new ArrayList<>();
    private String estado = "DETENIDO";
    private String cancionActual = "Ninguna";

    public void registrarObservador(ReproductorObserver obs) {
        observadores.add(obs);
    }

    public void removerObservador(ReproductorObserver obs) {
        observadores.remove(obs);
    }

    public void reproducir(String cancion) {
        this.cancionActual = cancion;
        this.estado = "REPRODUCIENDO";
        notificarVistas();
    }

    public void pausar() {
        this.estado = "PAUSADO";
        notificarVistas();
    }

    public void detener() {
        this.estado = "DETENIDO";
        this.cancionActual = "Ninguna";
        notificarVistas();
    }

    private void notificarVistas() {
        for (ReproductorObserver obs : observadores) {
            obs.actualizarEstado(estado, cancionActual);
        }
    }
}