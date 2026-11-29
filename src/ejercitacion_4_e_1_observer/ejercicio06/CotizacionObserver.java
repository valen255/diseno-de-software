package ejercitacion_4_e_1_observer.ejercicio06;

public interface CotizacionObserver {
    void actualizarCotizacion(String simbolo, double precio, double variacionPorcentual);
}