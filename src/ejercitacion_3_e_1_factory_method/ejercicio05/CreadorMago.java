package ejercitacion_3_e_1_factory_method.ejercicio05;

public class CreadorMago extends CreadorPersonaje {
    @Override
    public Personaje crearPersonaje() {
        return new Mago();
    }
}