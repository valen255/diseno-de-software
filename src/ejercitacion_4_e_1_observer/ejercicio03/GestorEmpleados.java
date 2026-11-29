package ejercitacion_4_e_1_observer.ejercicio03;

import java.util.ArrayList;
import java.util.List;

public class GestorEmpleados {
    private List<AuditoriaObserver> auditores = new ArrayList<>();

    public void agregarAuditor(AuditoriaObserver auditor) {
        auditores.add(auditor);
    }

    public void eliminarAuditor(AuditoriaObserver auditor) {
        auditores.remove(auditor);
    }

    public void registrarEmpleado(String nombre) {
        dispararAuditoria("ALTA: Se registró un nuevo empleado: " + nombre);
    }

    public void modificarEmpleado(String nombre) {
        dispararAuditoria("MODIFICACIÓN: Se actualizaron los datos del empleado: " + nombre);
    }

    public void eliminarEmpleado(String nombre) {
        dispararAuditoria("BAJA: Se eliminó del sistema al empleado: " + nombre);
    }

    private void dispararAuditoria(String evento) {
        for (AuditoriaObserver auditor : auditores) {
            auditor.registrarEvento(evento);
        }
    }
}