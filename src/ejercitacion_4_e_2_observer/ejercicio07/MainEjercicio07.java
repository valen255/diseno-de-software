package ejercitacion_4_e_2_observer.ejercicio07;

public class MainEjercicio07 {
    public static void main(String[] args) {
        PlataformaStreaming youtube = new PlataformaStreaming();

        UsuarioEspectador lucas = new UsuarioEspectador("lucas_dev");
        UsuarioEspectador martina = new UsuarioEspectador("marti_games");

        youtube.suscribirACanal("JavaMaster", lucas);
        youtube.suscribirACanal("ProGaming", martina);
        youtube.suscribirACanal("JavaMaster", martina);

        youtube.subirNuevoVideo("JavaMaster", "Patrones de Diseño en 10 minutos");
        youtube.subirNuevoVideo("ProGaming", "Final Mundial en Vivo");
    }
}