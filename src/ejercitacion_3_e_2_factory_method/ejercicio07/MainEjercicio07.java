package ejercitacion_3_e_2_factory_method.ejercicio07;

public class MainEjercicio07 {
    public static void main(String[] args) {
        FrameworkUI appWeb = new FrameworkEscritorio();
        appWeb.renderizarVista();

        System.out.println("---");

        FrameworkUI appCelular = new FrameworkMovil();
        appCelular.renderizarVista();
    }
}