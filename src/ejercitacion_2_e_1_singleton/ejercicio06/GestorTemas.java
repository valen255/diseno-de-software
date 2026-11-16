package ejercitacion_2_e_1_singleton.ejercicio06;

public class GestorTemas {
    private static GestorTemas instancia;
    private TemaVisual temaActivo;
    private String colorFondo;
    private String colorTexto;

    private GestorTemas() {
        aplicarTemaClaro();
    }

    public static GestorTemas getInstance() {
        if (instancia == null) {
            instancia = new GestorTemas();
        }
        return instancia;
    }

    public void cambiarTema(TemaVisual nuevoTema) {
        if (nuevoTema == TemaVisual.CLARO) {
            aplicarTemaClaro();
        } else {
            aplicarTemaOscuro();
        }
    }

    private void aplicarTemaClaro() {
        this.temaActivo = TemaVisual.CLARO;
        this.colorFondo = "#FFFFFF";
        this.colorTexto = "#1E1E1E";
    }

    private void aplicarTemaOscuro() {
        this.temaActivo = TemaVisual.OSCURO;
        this.colorFondo = "#121212";
        this.colorTexto = "#F5F5F5";
    }

    public String obtenerEstilosActuales() {
        return String.format("Tema: %s | Fondo: %s | Texto: %s", temaActivo, colorFondo, colorTexto);
    }
}