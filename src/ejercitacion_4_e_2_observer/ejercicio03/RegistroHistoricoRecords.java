package ejercitacion_4_e_2_observer.ejercicio03;

public class RegistroHistoricoRecords implements PuntuacionObserver {
    private int recordMaximo = 0;

    @Override
    public void onPuntuacionCambiada(int puntajeTotal) {
        if (puntajeTotal > recordMaximo) {
            recordMaximo = puntajeTotal;
            System.out.println("[Sistema Récords] 🏆 ¡Nuevo récord histórico registrado!: " + recordMaximo + " pts");
        }
    }
}