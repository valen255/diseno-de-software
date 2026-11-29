package ejercitacion_4_e_2_observer.ejercicio01;

import java.util.ArrayList;
import java.util.List;

public class Boton {
    private String etiqueta;
    private List<ClickObserver> oyentes = new ArrayList<>();

    public Boton(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public void agregarOyente(ClickObserver oyente) {
        oyentes.add(oyente);
    }

    public void removerOyente(ClickObserver oyente) {
        oyentes.remove(oyente);
    }

    public void simularClic() {
        System.out.println("[Componente Botón] Usuario hizo clic en: '" + etiqueta + "'");
        notificarClic();
    }

    private void notificarClic() {
        for (ClickObserver oyente : oyentes) {
            oyente.onClick(etiqueta);
        }
    }
}