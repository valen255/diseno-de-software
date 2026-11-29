package ejercitacion_4_e_2_observer.ejercicio06;

public class AlarmaLimiteDivisa implements DivisaObserver {
    private double limiteSuperior;

    public AlarmaLimiteDivisa(double limiteSuperior) {
        this.limiteSuperior = limiteSuperior;
    }

    @Override
    public void onCotizacionDivisa(String moneda, double tasaActual, double diferenciaPorcentual) {
        if (tasaActual >= limiteSuperior) {
            System.out.println("[🚨 ALARMA DIVISA] ¡" + moneda + " superó el límite de $" + limiteSuperior + "! Valor actual: $" + tasaActual);
        }
    }
}