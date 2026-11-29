package ejercitacion_4_e_2_observer.ejercicio06;

public class TablaConversion implements DivisaObserver {
    @Override
    public void onCotizacionDivisa(String moneda, double tasaActual, double diferenciaPorcentual) {
        System.out.println("[Tabla Conversión] 100 " + moneda + " = $" + String.format("%.2f", (100 * tasaActual)));
    }
}