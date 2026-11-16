package ejercitacion_3_e_2_factory_method.ejercicio05;

public class GeneradorDrones extends GeneradorEnemigos {
    @Override
    public Enemigo crearEnemigo() {
        return new DronCombate();
    }
}