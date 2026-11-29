package ejercitacion_4_e_2_observer.ejercicio09;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class ServerEventBus {
    private Map<String, List<AlertaServidorListener>> suscriptores = new ConcurrentHashMap<>();

    public void suscribir(String tipoAlerta, AlertaServidorListener listener) {
        suscriptores.computeIfAbsent(tipoAlerta, k -> new CopyOnWriteArrayList<>()).add(listener);
    }

    public void publicarAlerta(String tipoAlerta, String severidad, String detalle) {
        System.out.println("\n[ServerEventBus] Despachando alerta [" + tipoAlerta + "] (Severidad: " + severidad + ")");
        List<AlertaServidorListener> oyentes = suscriptores.get(tipoAlerta);
        if (oyentes != null) {
            for (AlertaServidorListener listener : oyentes) {
                try {
                    listener.onAlerta(severidad, detalle);
                } catch (Exception e) {
                    System.err.println("  [Aislamiento de Fallos] Un microservicio falló procesando la alerta, continuando con los demás...");
                }
            }
        }
    }
}