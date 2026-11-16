package ejercitacion_3_e_1_factory_method.ejercicio05;

public abstract class CreadorPersonaje {
    public abstract Personaje crearPersonaje();

    public Personaje reclutarHeroe() {
        Personaje p = crearPersonaje();
        p.equiparArmaInicial();
        return p;
    }
}
