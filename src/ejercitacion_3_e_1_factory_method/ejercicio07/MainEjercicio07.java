package ejercitacion_3_e_1_factory_method.ejercicio07;

public class MainEjercicio07 {
    public static void main(String[] args) {
        RenderizadorUI uiDesktop = new RenderizadorEscritorioOscuro();
        uiDesktop.dibujarPantalla();

        System.out.println("---");

        RenderizadorUI uiMobile = new RenderizadorMovilMinimalista();
        uiMobile.dibujarPantalla();
    }
}