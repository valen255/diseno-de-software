package ejercitacion_4_e_1_observer.ejercicio05;

public class CentralAlarmas implements SensorObserver {
    @Override
    public void actualizarAlerta(String ubicacion) {
        System.out.println("[Central de Alarmas] 🚨 Emitiendo sirenas generales por emergencia en: " + ubicacion);
    }
}