package ejercitacion_3_e_1_factory_method.ejercicio07;

public class BotonMinimalistaMovil implements ComponenteUI {
    @Override
    public void renderizar() {
        System.out.println("[Mobile Minimal UI] Renderizando Botón plano redondeado full-width.");
    }

    @Override
    public void interactuar() {
        System.out.println("[Mobile Minimal UI] Evento onTap táctil con vibración háptica.");
    }
}