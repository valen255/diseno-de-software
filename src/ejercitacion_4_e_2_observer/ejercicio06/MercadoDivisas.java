package ejercitacion_4_e_2_observer.ejercicio06;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MercadoDivisas {
    private String moneda;
    private double tasaActual;
    private List<DivisaObserver> observadores = new CopyOnWriteArrayList<>();

    public MercadoDivisas(String moneda, double tasaInicial) {
        this.moneda = moneda;
        this.tasaActual = tasaInicial;
    }

    public void suscribir(DivisaObserver obs) { observadores.add(obs); }
    public void desuscribir(DivisaObserver obs) { observadores.remove(obs); }

    public void actualizarTasa(double nuevaTasa) {
        double diferencia = ((nuevaTasa - tasaActual) / tasaActual) * 100;
        this.tasaActual = nuevaTasa;
        for (DivisaObserver obs : observadores) {
            obs.onCotizacionDivisa(moneda, tasaActual, diferencia);
        }
    }
}