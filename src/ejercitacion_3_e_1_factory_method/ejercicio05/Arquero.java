package ejercitacion_3_e_1_factory_method.ejercicio05;

public class Arquero implements Personaje {
    private final int vida = 110;
    private final int ataque = 32;
    private final int defensa = 12;
    private String arma;

    @Override
    public void equiparArmaInicial() {
        this.arma = "Arco Largo de Fresno y Carcaj";
    }

    @Override
    public void mostrarFicha() {
        System.out.printf("ARQUERO  | Vida: %d | Ataque: %d | Defensa: %d | Equipo: %s%n",
                vida, ataque, defensa, arma);
    }
}