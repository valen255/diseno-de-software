package ejercitacion_4_e_1_observer.ejercicio08;

public class NotificadorCorreo implements TareaObserver {
    @Override
    public void onTareaActualizada(String nombreTarea, String estado) {
        System.out.println("[Email Service] Enviando correo: La tarea '" + nombreTarea + "' cambió a estado: " + estado);
    }
}