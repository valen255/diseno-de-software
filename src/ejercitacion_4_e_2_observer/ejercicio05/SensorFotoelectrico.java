package ejercitacion_4_e_2_observer.ejercicio05;

import java.util.ArrayList;
import java.util.List;

public class SensorFotoelectrico {
    private List<LuminosidadObserver> actuadores = new ArrayList<>();

    public void vincularActuador(LuminosidadObserver obs) { actuadores.add(obs); }
    public void desvincularActuador(LuminosidadObserver obs) { actuadores.remove(obs); }

    public void detectarLuminosidad(int lux) {
        System.out.println("\n[Sensor Solar] Nivel de luz exterior detectado: " + lux + " lux");
        for (LuminosidadObserver obs : actuadores) {
            obs.onCambioLuz(lux);
        }
    }
}