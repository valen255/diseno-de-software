package ejercitacion_4_e_1_observer.ejercicio05;

public class SistemaRociadores implements SensorObserver {
    @Override
    public void actualizarAlerta(String ubicacion) {
        System.out.println("[Sistema Rociadores] 💧 Activando válvulas de agua en la zona: " + ubicacion);
    }
}