package ejercitacion_4_e_1_observer.ejercicio01;

import java.util.ArrayList;
import java.util.List;

public class EstacionMeteorologica {
    private List<Observador> observadores = new ArrayList<>();
    private double temperatura;

    public void agregarObservador(Observador obs) {
        observadores.add(obs);
    }

    public void eliminarObservador(Observador obs) {
        observadores.remove(obs);
    }

    public void setTemperatura(double nuevaTemperatura) {
        this.temperatura = nuevaTemperatura;
        notificarObservadores();
    }

    private void notificarObservadores() {
        for (Observador obs : observadores) {
            obs.actualizar(temperatura);
        }
    }
}