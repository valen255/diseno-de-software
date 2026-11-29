package ejercitacion_4_e_2_observer.ejercicio03;

public class PantallaPrincipalJuego implements PuntuacionObserver {
    @Override
    public void onPuntuacionCambiada(int puntajeTotal) {
        System.out.println("[HUD Pantalla] 🎮 SCORE: " + puntajeTotal + " pts");
    }
}