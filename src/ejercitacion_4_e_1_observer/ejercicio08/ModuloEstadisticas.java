package ejercitacion_4_e_1_observer.ejercicio08;

public class ModuloEstadisticas implements TareaObserver {
    @Override
    public void onTareaActualizada(String nombreTarea, String estado) {
        System.out.println("[Métrica de Proyecto] Registrando en estadísticas métrica de tarea: " + nombreTarea + " [" + estado + "]");
    }
}