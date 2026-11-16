package ejercitacion_2_e_2_singleton.ejercicio07;

public class MainEjercicio07 {
    public static void main(String[] args) {
        GeneradorTurnosRecepcion term1 = GeneradorTurnosRecepcion.getInstance();
        GeneradorTurnosRecepcion term2 = GeneradorTurnosRecepcion.getInstance();
        GeneradorTurnosRecepcion term3 = GeneradorTurnosRecepcion.getInstance();

        GeneradorTurnosRecepcion[] terminales = {term1, term2, term3};
        String[] nombres = {"Terminal A", "Terminal B", "Terminal C"};

        for (int i = 0; i < 21; i++) {
            int idx = i % 3;
            terminales[idx].generarSiguienteNumero(nombres[idx]);
        }

        System.out.println("Último número emitido (sin incrementar): " + term1.consultarUltimoNumero());
        System.out.println("=== HISTORIAL DE TICKETS ===");
        term2.obtenerHistorial().forEach(System.out::println);
    }
}