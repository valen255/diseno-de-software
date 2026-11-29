package ejercitacion_4_e_1_observer.ejercicio03;

public class MainEjercicio03 {
    public static void main(String[] args) {
        GestorEmpleados sistema = new GestorEmpleados();

        AuditoriaObserver consola = new ModuloConsola();
        AuditoriaObserver archivo = new ModuloArchivoBitacora();

        sistema.agregarAuditor(consola);
        sistema.agregarAuditor(archivo);

        System.out.println("--- Operación 1 ---");
        sistema.registrarEmpleado("Ana Pérez");

        System.out.println("\n--- Operación 2 (Quitando auditor de archivo temporalmente) ---");
        sistema.eliminarAuditor(archivo);
        sistema.modificarEmpleado("Ana Pérez");
    }
}