package ejercitacion_3_e_1_factory_method.ejercicio07;

public class BotonOscuroEscritorio implements ComponenteUI {
    @Override
    public void renderizar() {
        System.out.println("[Desktop Dark UI] Renderizando Botón #1E1E1E con borde metálico y hover.");
    }

    @Override
    public void interactuar() {
        System.out.println("[Desktop Dark UI] Evento onClick ejecutado con puntero de mouse.");
    }
}