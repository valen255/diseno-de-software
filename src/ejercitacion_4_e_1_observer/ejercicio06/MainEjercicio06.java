package ejercitacion_4_e_1_observer.ejercicio06;

public class MainEjercicio06 {
    public static void main(String[] args) {
        MercadoBursatil accion = new MercadoBursatil("AAPL", 150.0);

        accion.agregarObservador(new PanelGrafico());
        accion.agregarObservador(new PanelTabla());
        accion.agregarObservador(new AlertaVolatilidad());

        System.out.println("--- Actualización leve ---");
        accion.setNuevoPrecio(152.0);

        System.out.println("\n--- Actualización brusca (Volatilidad) ---");
        accion.setNuevoPrecio(160.5);
    }
}