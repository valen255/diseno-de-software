package ejercitacion_2_e_2_singleton.ejercicio08;

import java.time.LocalDate;

public class MainEjercicio08 {
    public static void main(String[] args) {
        RegistroInsumos deposito = RegistroInsumos.getInstance();
        RegistroInsumos consultorios = RegistroInsumos.getInstance();
        RegistroInsumos laboratorio = RegistroInsumos.getInstance();

        deposito.registrarMovimiento("GUANTES-M", TipoMovimiento.ENTRADA, 500, "Depósito", LocalDate.now());
        consultorios.registrarMovimiento("GUANTES-M", TipoMovimiento.SALIDA, 120, "Consultorios", LocalDate.now());
        laboratorio.registrarMovimiento("GUANTES-M", TipoMovimiento.SALIDA, 80, "Laboratorio", LocalDate.now());

        System.out.println("Saldo actual GUANTES-M: " + deposito.calcularSaldo("GUANTES-M"));
        System.out.println("=== HISTORIAL COMPLETO ===");
        laboratorio.obtenerHistorialCompleto().forEach(System.out::println);
    }
}