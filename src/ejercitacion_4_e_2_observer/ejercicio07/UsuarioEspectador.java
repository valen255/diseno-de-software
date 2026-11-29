package ejercitacion_4_e_2_observer.ejercicio07;

public class UsuarioEspectador extends SuscriptorObserver {
    private String username;

    public UsuarioEspectador(String username) { this.username = username; }

    @Override
    public void recibirAlertaVideo(String nombreCanal, String tituloVideo) {
        System.out.println("-> Notificación emergente para @" + username + ": [" + nombreCanal + "] publicó '" + tituloVideo + "'");
    }
}