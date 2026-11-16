package ejercitacion_3_e_2_factory_method.ejercicio05;

public class DronCombate implements Enemigo {
    private final int salud = 65;
    private final int danoAtaque = 28;
    private final double velocidad = 9.2;
    private String tactica;

    @Override
    public void asignarComportamientoTactico() {
        this.tactica = "Flanqueo aéreo rápido y ráfagas láser";
    }

    @Override
    public void mostrarEstado() {
        System.out.printf("DRON DE COMBATE | Salud: %d | Daño: %d | Vel: %.1f | Táctica: %s%n",
                salud, danoAtaque, velocidad, tactica);
    }
}