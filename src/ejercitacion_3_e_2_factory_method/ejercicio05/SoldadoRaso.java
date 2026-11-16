package ejercitacion_3_e_2_factory_method.ejercicio05;

public class SoldadoRaso implements Enemigo {
    private final int salud = 100;
    private final int danoAtaque = 15;
    private final double velocidad = 4.5;
    private String tactica;

    @Override
    public void asignarComportamientoTactico() {
        this.tactica = "Cobertura terrestre y avance en escuadra";
    }

    @Override
    public void mostrarEstado() {
        System.out.printf("SOLDADO RASO    | Salud: %d | Daño: %d | Vel: %.1f | Táctica: %s%n",
                salud, danoAtaque, velocidad, tactica);
    }
}