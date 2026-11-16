package ejercitacion_3_e_1_factory_method.ejercicio05;

import java.util.List;

public class MainEjercicio05 {
    public static void main(String[] args) {
        List<CreadorPersonaje> gremio = List.of(
                new CreadorGuerrero(),
                new CreadorMago(),
                new CreadorArquero()
        );

        for (CreadorPersonaje creador : gremio) {
            Personaje heroe = creador.reclutarHeroe();
            heroe.mostrarFicha();
        }
    }
}