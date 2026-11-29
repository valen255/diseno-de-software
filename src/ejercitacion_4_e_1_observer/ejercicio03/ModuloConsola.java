package ejercitacion_4_e_1_observer.ejercicio03;

public class ModuloConsola implements AuditoriaObserver {
    @Override
    public void registrarEvento(String mensajeAccion) {
        System.out.println("[AUDITORÍA CONSOLA] 🖥️ " + mensajeAccion);
    }
}