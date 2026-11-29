package ejercitacion_4_e_1_observer.ejercicio06;

public class AlertaVolatilidad implements CotizacionObserver {
    @Override
    public void actualizarCotizacion(String simbolo, double precio, double variacion) {
        if (Math.abs(variacion) > 3.0) {
            System.out.println("[⚠️ ALERTA VOLATILIDAD] El activo " + simbolo + " sufrió una variación fuerte de " + String.format("%.2f", variacion) + "%");
        }
    }
}