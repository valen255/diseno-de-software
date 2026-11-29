package ejercitacion_4_e_1_observer.ejercicio05;

public class ServicioConserjeria implements SensorObserver {
    @Override
    public void actualizarAlerta(String ubicacion) {
        System.out.println("[Conserjería] 📞 Llamando a bomberos y evacuando planta: " + ubicacion);
    }
}