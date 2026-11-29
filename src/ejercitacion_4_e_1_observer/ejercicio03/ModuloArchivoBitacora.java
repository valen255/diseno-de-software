package ejercitacion_4_e_1_observer.ejercicio03;

public class ModuloArchivoBitacora implements AuditoriaObserver {
    @Override
    public void registrarEvento(String mensajeAccion) {
        System.out.println("[AUDITORÍA ARCHIVO] 📁 Guardando en log.txt -> " + mensajeAccion);
    }
}