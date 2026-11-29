package ejercitacion_4_e_1_observer.ejercicio09;

public class MainEjercicio09 {
    public static void main(String[] args) {
        EventBus bus = new EventBus();

        bus.suscribir("UsuarioRegistrado", new ServicioEmail());
        bus.suscribir("PagoAprobado", new ServicioFacturacion());

        bus.publicar("UsuarioRegistrado", "juan.perez@email.com");
        bus.publicar("PagoAprobado", "TXN-998823");
    }
}