package ejercitacion_4_e_2_observer.ejercicio06;

public class MainEjercicio06 {
    public static void main(String[] args) {
        MercadoDivisas dolar = new MercadoDivisas("USD/ARS", 1050.0);

        dolar.suscribir(new GraficoTendencia());
        dolar.suscribir(new TablaConversion());
        dolar.suscribir(new AlarmaLimiteDivisa(1100.0));

        System.out.println("--- Fluctuación leve ---");
        dolar.actualizarTasa(1065.0);

        System.out.println("\n--- Salto de cotización ---");
        dolar.actualizarTasa(1110.0);
    }
}