package ejercitacion_4_e_2_observer.ejercicio05;

public class LucesInteriores implements LuminosidadObserver {
    @Override
    public void onCambioLuz(int lux) {
        if (lux > 800) {
            System.out.println("[Luces Interiores] 💡 Atenuando iluminación artificial al 10% para ahorrar energía.");
        } else {
            System.out.println("[Luces Interiores] 💡 Encendiendo luces interiores al 90%.");
        }
    }
}