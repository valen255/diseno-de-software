package ejercitacion_2_e_2_singleton.ejercicio06;

import java.time.LocalTime;

public class MainEjercicio06 {
    public static void main(String[] args) {
        System.out.println("Instancias creadas antes de solicitar: " + ConfiguracionHospital.getContadorCreaciones());

        ConfiguracionHospital recepcion = ConfiguracionHospital.getInstance();
        ConfiguracionHospital consultorios = ConfiguracionHospital.getInstance();

        System.out.println("Instancias creadas tras solicitar en ambos módulos: " + ConfiguracionHospital.getContadorCreaciones());

        recepcion.setNombreHospital("Hospital Central Mendoza");
        recepcion.actualizarHorarios(LocalTime.of(7, 30), LocalTime.of(21, 0));
        recepcion.setDuracionTurnoMinutos(20);

        System.out.println("Vista desde Consultorios: " + consultorios.getResumen());
    }
}