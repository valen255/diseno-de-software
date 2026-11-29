package ejercitacion_4_e_2_observer.ejercicio07;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PlataformaStreaming {
    private Map<String, List<SuscriptorObserver>> canales = new HashMap<>();

    public void suscribirACanal(String canalId, SuscriptorObserver usuario) {
        canales.computeIfAbsent(canalId, k -> new ArrayList<>()).add(usuario);
    }

    public void desuscribirDeCanal(String canalId, SuscriptorObserver usuario) {
        if (canales.containsKey(canalId)) {
            canales.get(canalId).remove(usuario);
        }
    }

    public void subirNuevoVideo(String canalId, String tituloVideo) {
        System.out.println("\n[Streaming] El canal '" + canalId + "' subió: \"" + tituloVideo + "\"");
        if (canales.containsKey(canalId)) {
            for (SuscriptorObserver usuario : canales.get(canalId)) {
                usuario.recibirAlertaVideo(canalId, tituloVideo);
            }
        }
    }
}