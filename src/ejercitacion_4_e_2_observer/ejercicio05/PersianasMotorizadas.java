package ejercitacion_4_e_2_observer.ejercicio05;

public class PersianasMotorizadas implements LuminosidadObserver {
    @Override
    public void onCambioLuz(int lux) {
        if (lux > 800) {
            System.out.println("[Persianas] 🪟 Luz solar intensa. Cerrando persianas al 80%.");
        } else {
            System.out.println("[Persianas] 🪟 Luz moderada/baja. Abriendo persianas completamente.");
        }
    }
}