package ejercitacion_2_e_2_singleton.ejercicio10;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class MainEjercicio10 {
    public static void main(String[] args) throws InterruptedException {
        AdministradorTurnos recepcion = AdministradorTurnos.getInstance();
        AdministradorTurnos autoservicio = AdministradorTurnos.getInstance();

        LocalDate fecha = LocalDate.of(2026, 11, 20);
        LocalTime horaCritica = LocalTime.of(10, 0);
        recepcion.cargarHorarioDisponible("Dra. Gómez", fecha, horaCritica);
        recepcion.cargarHorarioDisponible("Dra. Gómez", fecha, LocalTime.of(10, 30));

        ExecutorService executor = Executors.newFixedThreadPool(20);
        CountDownLatch partidaSimultanea = new CountDownLatch(1);
        List<Future<Boolean>> resultados = new ArrayList<>();

        for (int i = 1; i <= 20; i++) {
            final String paciente = "Paciente_" + i;
            resultados.add(executor.submit(() -> {
                partidaSimultanea.await();
                return AdministradorTurnos.getInstance().reservarTurno(paciente, "Dra. Gómez", fecha, horaCritica);
            }));
        }

        partidaSimultanea.countDown();
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        long exitosos = resultados.stream().filter(f -> {
            try {
                return f.get();
            } catch (Exception e) {
                return false;
            }
        }).count();

        System.out.println("Solicitudes exitosas para las 10:00 (debe ser 1): " + exitosos);
        System.out.println("\n=== AGENDA VISTA DESDE AUTOSERVICIO ===");
        autoservicio.consultarAgenda().forEach(System.out::println);

        System.out.println("\nCancelar horario inexistente (12:00): " + recepcion.cancelarTurno("Dra. Gómez", fecha, LocalTime.of(12, 0)));
        System.out.println("Cancelar turno ocupado (10:00): " + recepcion.cancelarTurno("Dra. Gómez", fecha, horaCritica));
        System.out.println("Agenda tras liberación: " + autoservicio.consultarAgenda());
    }
}