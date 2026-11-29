package ejercitacion_4_e_1_observer.ejercicio10;

class MainEjercicio10 {
    public static void main(String[] args) {
        ClienteBancario cliente = new ClienteBancario("CLI-44552", "BAJO");

        cliente.agregarObservador(new CumplimientoLegal());
        cliente.agregarObservador(new PrevencionLavado());
        cliente.agregarObservador(new ReporteRegulatorio());

        System.out.println("--- Actualizando perfil a ALTO RIESGO ---");
        cliente.actualizarPerfilRiesgo("ALTO");
    }
}