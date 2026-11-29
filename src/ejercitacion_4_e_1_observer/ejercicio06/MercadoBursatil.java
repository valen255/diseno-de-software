package ejercitacion_4_e_1_observer.ejercicio06;

import java.util.ArrayList;
import java.util.List;

public class MercadoBursatil {
    private String simbolo;
    private double precioActual;
    private List<CotizacionObserver> observadores = new ArrayList<>();

    public MercadoBursatil(String simbolo, double precioInicial) {
        this.simbolo = simbolo;
        this.precioActual = precioInicial;
    }

    public void agregarObservador(CotizacionObserver obs) { observadores.add(obs); }
    public void eliminarObservador(CotizacionObserver obs) { observadores.remove(obs); }

    public void setNuevoPrecio(double nuevoPrecio) {
        double variacion = ((nuevoPrecio - precioActual) / precioActual) * 100;
        this.precioActual = nuevoPrecio;
        notificarPaneles(variacion);
    }

    private void notificarPaneles(double variacion) {
        for (CotizacionObserver obs : observadores) {
            obs.actualizarCotizacion(simbolo, precioActual, variacion);
        }
    }
}