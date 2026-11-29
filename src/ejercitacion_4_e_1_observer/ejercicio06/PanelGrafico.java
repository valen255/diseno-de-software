package ejercitacion_4_e_1_observer.ejercicio06;

public class PanelGrafico implements CotizacionObserver {
    @Override
    public void actualizarCotizacion(String simbolo, double precio, double variacion) {
        System.out.println("[Gráfico de Líneas] Activo: " + simbolo + " | Nuevo Precio: $" + precio + " (Var: " + String.format("%.2f", variacion) + "%)");
    }
}