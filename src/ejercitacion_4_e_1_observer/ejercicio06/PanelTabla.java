package ejercitacion_4_e_1_observer.ejercicio06;

public class PanelTabla implements CotizacionObserver {
    @Override
    public void actualizarCotizacion(String simbolo, double precio, double variacion) {
        System.out.println("[Tabla Resumen] " + simbolo + " -> Cotización actualizada: $" + precio);
    }
}