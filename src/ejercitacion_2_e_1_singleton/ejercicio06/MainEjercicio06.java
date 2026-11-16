package ejercitacion_2_e_1_singleton.ejercicio06;

public class MainEjercicio06 {
    public static void main(String[] args) {
        GestorTemas vistaPrincipal = GestorTemas.getInstance();
        GestorTemas barraLateral = GestorTemas.getInstance();

        System.out.println("Inicio -> " + barraLateral.obtenerEstilosActuales());

        vistaPrincipal.cambiarTema(TemaVisual.OSCURO);
        System.out.println("Tras cambio en Vista Principal, Barra Lateral lee -> " + barraLateral.obtenerEstilosActuales());
    }
}