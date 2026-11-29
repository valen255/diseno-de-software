package ejercitacion_4_e_2_observer.ejercicio03;

public class MainEjercicio03 {
    public static void main(String[] args) {
        GestorPuntuacion juego = new GestorPuntuacion();
        PuntuacionObserver hud = new PantallaPrincipalJuego();
        PuntuacionObserver records = new RegistroHistoricoRecords();

        juego.registrarOyente(hud);
        juego.registrarOyente(records);

        System.out.println("--- Obstáculo destruido (+100) ---");
        juego.sumarPuntos(100);

        System.out.println("\n--- Moneda recolectada (+250) ---");
        juego.sumarPuntos(250);
    }
}