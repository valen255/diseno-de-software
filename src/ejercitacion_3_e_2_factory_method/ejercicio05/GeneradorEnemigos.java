package ejercitacion_3_e_2_factory_method.ejercicio05;

public abstract class GeneradorEnemigos {
    public abstract Enemigo crearEnemigo();

    public Enemigo desplegarEnMapa() {
        Enemigo enemigo = crearEnemigo();
        enemigo.asignarComportamientoTactico();
        return enemigo;
    }
}