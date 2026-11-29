package ejercitacion_4_e_1_observer.ejercicio09;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventBus {
    private Map<String, List<EventListener>> listeners = new HashMap<>();

    public void suscribir(String tipoEvento, EventListener listener) {
        listeners.computeIfAbsent(tipoEvento, k -> new ArrayList<>()).add(listener);
    }

    public void publicar(String tipoEvento, String payload) {
        System.out.println("\n[EventBus] Publicando evento: " + tipoEvento);
        if (listeners.containsKey(tipoEvento)) {
            for (EventListener listener : listeners.get(tipoEvento)) {
                try {
                    listener.onEvent(payload);
                } catch (Exception e) {
                    System.err.println("[Error aislado] Un oyente falló, pero la ejecución continúa.");
                }
            }
        }
    }
}