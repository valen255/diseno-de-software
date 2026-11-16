package ejercitacion_3_e_2_factory_method.ejercicio05;

import java.util.List;

public class MainEjercicio05 {
    public static void main(String[] args) {
        List<GeneradorEnemigos> oleada = List.of(
                new GeneradorSoldados(),
                new GeneradorDrones(),
                new GeneradorSoldados()
        );

        for (GeneradorEnemigos spawner : oleada) {
            Enemigo e = spawner.desplegarEnMapa();
            e.mostrarEstado();
        }
    }
}