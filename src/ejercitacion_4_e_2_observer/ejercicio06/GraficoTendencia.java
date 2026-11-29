package ejercitacion_4_e_2_observer.ejercicio06;

public class GraficoTendencia implements DivisaObserver {
    @Override
    public void onCotizacionDivisa(String moneda, double tasaActual, double diferenciaPorcentual) {
        System.out.println("[Gráfico Tendencia] " + moneda + ": $" + tasaActual + " (" + String.format("%.2f", diferenciaPorcentual) + "%)");
    }
}