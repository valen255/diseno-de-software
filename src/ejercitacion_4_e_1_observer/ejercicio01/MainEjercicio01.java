package ejercitacion_4_e_1_observer.ejercicio01;

public class MainEjercicio01 {
    public static void main(String[] args) {
        EstacionMeteorologica estacion = new EstacionMeteorologica();

        Observador pantallaEdificio = new PantallaLED();
        Observador appMovil = new PantallaMovil();

        estacion.agregarObservador(pantallaEdificio);
        estacion.agregarObservador(appMovil);

        System.out.println("--- Cambio de temperatura a 24.5 °C ---");
        estacion.setTemperatura(24.5);

        System.out.println("\n--- Eliminando pantalla LED y cambiando temperatura a 26.0 °C ---");
        estacion.eliminarObservador(pantallaEdificio);
        estacion.setTemperatura(26.0);
    }
}