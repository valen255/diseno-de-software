package ejercitacion_4_e_1_observer.ejercicio05;

import java.util.ArrayList;
import java.util.List;

public class SensorHumo {
    private String ubicacion;
    private List<SensorObserver> receptores = new ArrayList<>();

    public SensorHumo(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public void registrarReceptor(SensorObserver obs) { receptores.add(obs); }
    public void removerReceptor(SensorObserver obs) { receptores.remove(obs); }

    public void detectarHumo() {
        System.out.println("\n[SENSOR] 🔥 ¡HUMO DETECTADO en " + ubicacion + "!");
        notificarReceptores();
    }

    private void notificarReceptores() {
        for (SensorObserver obs : receptores) {
            obs.actualizarAlerta(ubicacion);
        }
    }
}