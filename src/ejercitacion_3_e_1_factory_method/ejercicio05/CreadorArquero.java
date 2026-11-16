package ejercitacion_3_e_1_factory_method.ejercicio05;

public class CreadorArquero extends CreadorPersonaje {
    @Override
    public Personaje crearPersonaje() {
        return new Arquero();
    }
}