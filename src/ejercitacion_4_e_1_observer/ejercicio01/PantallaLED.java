package ejercitacion_4_e_1_observer.ejercicio01;

public class PantallaLED implements Observador {
    @Override
    public void actualizar(double temperatura) {
        System.out.println("[Pantalla LED] Nueva temperatura en edificio: " + temperatura + " °C");
    }
}