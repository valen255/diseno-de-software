package ejercitacion_4_e_1_observer.ejercicio07;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PortalNoticias {
    private Map<String, List<LectorObserver>> suscripciones = new HashMap<>();

    public void suscribir(String categoria, LectorObserver lector) {
        suscripciones.computeIfAbsent(categoria, k -> new ArrayList<>()).add(lector);
    }

    public void cancelarSuscripcion(String categoria, LectorObserver lector) {
        if (suscripciones.containsKey(categoria)) {
            suscripciones.get(categoria).remove(lector);
        }
    }

    public void publicarArticulo(String categoria, String titulo) {
        System.out.println("\n[Portal] Nuevo artículo publicado en [" + categoria + "]: " + titulo);
        if (suscripciones.containsKey(categoria)) {
            for (LectorObserver lector : suscripciones.get(categoria)) {
                lector.recibirNoticia(categoria, titulo);
            }
        }
    }
}