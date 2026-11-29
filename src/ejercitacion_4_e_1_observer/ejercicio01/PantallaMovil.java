package ejercitacion_4_e_1_observer.ejercicio01;

public class PantallaMovil implements Observador {
    @Override
    public void actualizar(double temperatura) {
        System.out.println("[App Móvil] Alerta de clima: La temperatura cambió a " + temperatura + " °C");
    }
}